package com.re.btth3.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateKeeperRequest(
        @NotBlank String fullName,
        @NotBlank String staffCode
) {
}

