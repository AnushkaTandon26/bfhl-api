package com.bajaj.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ErrorResponse(
        @JsonProperty("is_success")
        boolean success,
        String message
) {
}
