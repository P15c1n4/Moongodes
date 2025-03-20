package com.moongodes.site.dtos;

import jakarta.validation.constraints.*;


public record CreateAccountDto(
        @Pattern(regexp = "^[a-zA-Z0-9]*$", message = "Only letters and numbers are allowed as username.")
        @NotNull(message = "Invalid user name")
        @NotBlank(message = "Invalid password")
        @NotEmpty(message = "Invalid password")
        @Size(min = 4, max = 12, message = "Invalid password")
        String login,

        @NotBlank(message = "Invalid password")
        @NotEmpty(message = "Invalid password")
        @NotNull(message = "Invalid password")
        @Size(min = 8, message = "Invalid password")
        String password) {

}
