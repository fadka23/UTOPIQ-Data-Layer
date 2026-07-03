package com.example.data_layer.Controller;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class DatabaseStatus {
    private boolean connected;
    private String databaseName;
    private String message;
}
