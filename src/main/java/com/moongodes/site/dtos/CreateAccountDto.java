package com.moongodes.site.dtos;

import jakarta.validation.constraints.*;


public record CreateAccountDto(
        @Pattern(regexp = "^[a-zA-Z0-9]*$", message = "Only alphanumerics are allowed as username.")
        @NotNull(message = "Invalid user name")
        @NotBlank(message = "Invalid user name")
        @NotEmpty(message = "Invalid user name")
        @Size(min = 4, max = 12, message = "Invalid user name")
        String login,

        @NotBlank(message = "Invalid password")
        @NotEmpty(message = "Invalid password")
        @NotNull(message = "Invalid password")
        @Size(min = 8, message = "Invalid password")
        String password) {

}
