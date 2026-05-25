package com.example.E_library.Services;

import com.example.E_library.Model.*;
import com.example.E_library.Repository.BookRepository;
import com.example.E_library.Repository.StudentRepository;
import com.example.E_library.Repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class TransactionService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private TransactionRepository transactionRepository;
    @Value("${Student.maxBooksAllowed}")
    private Integer maxBooksAllowed;
    @Value("${book.max.day.allowed}")
    private Integer maxDaysAllowed;
    @Value("${fine.per.day}")
    private Integer finePerDay;

    public String initiate(Long studentId, Long bookId, TransactionType transactionType) throws Exception {
        switch (transactionType) {
            case ISSUANCE:
                return initiateIssuance(studentId, bookId);

            case RETURN:
                return initiateReturn(studentId, bookId);

            default:
                throw new Exception("INVALID TRANSACTION TYPE");
        }
    }

    // ---------------------------------------------------
    //                  ISSUE PROCESS
    // ---------------------------------------------------

    private String initiateIssuance(Long studentId, Long bookId) throws Exception {

        // Step 1: Fetch student + book
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new Exception("Student not found!"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new Exception("Book not found!"));

        // Step 2: VALIDATIONS
        // A. Book already issued?
        if (book.getStudent() != null) {
            throw new Exception("Book is already issued to another student!");
        }

        // B. Student book limit (max 3 books)
        if (student.getBooks().size() >= this.maxBooksAllowed) {
            throw new Exception("Student has reached maximum book limit!");
        }

        // Step 3: Assign book to student
        book.setStudent(student);
        student.getBooks().add(book);

        bookRepository.save(book);

        // Step 4: Log transaction
        Transaction transaction = Transaction.builder()
                .student(student)
                .book(book)
                .transactionType(TransactionType.ISSUANCE)
                .build();

        transactionRepository.save(transaction);

        // Step 5: Return message
        return "Book issued successfully to " + student.getName();
    }

    // ---------------------------------------------------
    //                  RETURN PROCESS
    // ---------------------------------------------------
    private int getFine(Book book, Student student) throws Exception {

        Transaction issuedTxn =
                this.transactionRepository.findTopByBookAndStudentAndTransactionTypeAndTransactionStatus(
                        book,
                        student,
                        TransactionType.ISSUANCE,
                        TransactionStatus.SUCCESS
                );

        if (issuedTxn == null) {
            throw new Exception("No previous issuance transaction found!");
        }

        // Time calculations
        long issuedTimeInMillis = issuedTxn.getUpdatedOn().getTime();
        long timePassedInMillis = System.currentTimeMillis() - issuedTimeInMillis;

        long daysPassed = TimeUnit.DAYS.convert(timePassedInMillis, TimeUnit.MILLISECONDS);

        // Apply fine only if late
        if (daysPassed > maxDaysAllowed) {
            long extraDays = daysPassed - maxDaysAllowed;
            return (int) (extraDays * finePerDay);
        }

        return 0;
    }
    private String initiateReturn(Long studentId, Long bookId) throws Exception {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new Exception("Student not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new Exception("Book not found"));

        if (book.getStudent() == null || book.getStudent().getId() != studentId) {
            throw new Exception("This student does not hold this book!");
        }

        // Calculate fine
        int fineAmount = getFine(book, student);

        // detach book
        book.setStudent(null);
        student.getBooks().remove(book);
        bookRepository.save(book);

        // Transaction
        Transaction txn = Transaction.builder()
                .book(book)
                .student(student)
                .Fine(fineAmount)
                .transactionType(TransactionType.RETURN)
                .transactionStatus(TransactionStatus.SUCCESS)
                .build();

        transactionRepository.save(txn);

        return "Book returned successfully. Fine: " + fineAmount;
    }


}
