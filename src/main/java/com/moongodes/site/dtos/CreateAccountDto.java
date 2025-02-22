package com.moongodes.site.dtos;

import com.moongodes.site.entity.UserRole;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateAccountDto(
        UUID userId,
        @NotNull(message = "Invalid user name")
        @Size(min = 4, max = 12)
        String userName,
        @NotNull(message = "Invalid password")
        @Size(min = 8)
        String password,
        boolean active,
        UserRole role) {

}
