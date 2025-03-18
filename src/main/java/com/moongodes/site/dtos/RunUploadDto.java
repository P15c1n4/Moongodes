package com.moongodes.site.dtos;

import jakarta.validation.constraints.NotNull;

public record RunUploadDto(@NotNull(message = "No data received.") String webSafeBase64) {
}
