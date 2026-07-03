package com.example.data_layer.Controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DatabaseController {
    private final JdbcTemplate jdbcTemplate;

    public DatabaseController(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/api/databse/ping")
    public DatabaseStatus pingDatabase(){
        String databaseName = jdbcTemplate.queryForObject("select current_database()", String.class);
        return new DatabaseStatus(
            true,
            databaseName,
            "PostgresSQL connection is OK"
        );
    }
}
