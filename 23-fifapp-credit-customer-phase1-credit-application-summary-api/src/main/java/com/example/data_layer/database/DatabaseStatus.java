package com.example.data_layer.database;

public class DatabaseStatus {

    public DatabaseStatus(){};
    
    private boolean connected;
    private String databaseName;
    private String message;
    public DatabaseStatus(boolean connected, String databaseName, String message) {
        this.connected = connected;
        this.databaseName = databaseName;
        this.message = message;
    }
    public boolean isConnected() {
        return connected;
    }
    public void setConnected(boolean connected) {
        this.connected = connected;
    }
    public String getDatabaseName() {
        return databaseName;
    }
    public void setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}
