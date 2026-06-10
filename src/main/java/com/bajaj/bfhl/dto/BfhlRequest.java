package com.bajaj.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BfhlRequest(
        @NotNull(message = "data is required")
        List<Object> data
) {
}
