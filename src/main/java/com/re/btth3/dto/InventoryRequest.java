package com.re.btth3.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InventoryRequest(
        @NotBlank String sku,
        @NotNull @Min(1) Long quantity,
        @NotNull Long keeperId
) {
}

