package com.legalassist.payload.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChatSessionRequest {
    @NotBlank
    private String title;
}