package com.example.data_layer.database;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class DatabaseSchemaStatus {
    private String schemaName;
    private List<String> tables;
    private String message;
}