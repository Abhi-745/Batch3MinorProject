package com.example.batch3minorproject.dtos;

import com.example.batch3minorproject.models.Admin;
import com.example.batch3minorproject.models.User;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAdminRequest {

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    private String name;

    public Admin toAdmin() {
        return Admin.builder()
                .name(this.name)
                .user(User.builder()
                        .username(this.username)
                        .password(this.password)
                        .build())
                .build();
    }
}
