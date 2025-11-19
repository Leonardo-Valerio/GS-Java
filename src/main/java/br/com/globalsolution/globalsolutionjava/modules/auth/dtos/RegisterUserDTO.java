package br.com.globalsolution.globalsolutionjava.modules.auth.dtos;

import br.com.globalsolution.globalsolutionjava.modules.auth.entities.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterUserDTO(
        @NotBlank
        String name,

        @NotBlank
        @Email
        String email,

        @NotBlank
        @Size(min = 6, message = "Password must be at least 6 characters long")
        String password,

        @NotNull
        Role role
) {
}