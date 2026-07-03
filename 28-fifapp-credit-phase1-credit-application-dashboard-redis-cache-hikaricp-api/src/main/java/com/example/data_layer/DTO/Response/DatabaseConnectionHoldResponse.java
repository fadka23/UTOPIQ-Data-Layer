package com.example.data_layer.DTO.Response;

import com.example.data_layer.database.DatabasePoolStatus;

public record DatabaseConnectionHoldResponse(
        String message,
        long durationMs,
        String connectionDescription,
        DatabasePoolStatus poolStatusWhileHeld) {
}