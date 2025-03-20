package com.moongodes.site.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record RecoveryRunsDto(
        @NotNull
        @Min(1)
        int page) {

}
