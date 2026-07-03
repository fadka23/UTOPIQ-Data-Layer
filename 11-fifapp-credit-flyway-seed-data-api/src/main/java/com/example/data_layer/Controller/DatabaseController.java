package com.example.data_layer.Controller;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.data_layer.Config.DatabaseCustomerRow;
import com.example.data_layer.Config.DatabaseSchemaStatus;
import com.example.data_layer.Config.DatabaseStatus;

@RestController
public class DatabaseController {
    private final JdbcTemplate jdbcTemplate;

    public DatabaseController(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/api/database/ping")
    public DatabaseStatus pingDatabase(){
        String databaseName = jdbcTemplate.queryForObject("select current_database()", String.class);
        return new DatabaseStatus(
            true,
            databaseName,
            "PostgresSQL connection is OK"
        );
    }

    @GetMapping("/api/database/schema")
    public DatabaseSchemaStatus getDatabaseSchema(){
        jdbcTemplate.execute("CREATE SCHEMA IF NOT EXISTS flyway_training");
        List<String> tables = jdbcTemplate.queryForList(
            """
                select table_name 
                from information_schema.tables 
                where table_schema = 'flyway_trainig' 
                order by table_name
            """,
            String.class
        );

        return new DatabaseSchemaStatus(
            "flyway_training",
            tables,
            "Flyway migration has prepared the database schema"
        );
    }

    @GetMapping("/api/database/customers")
    public List<DatabaseCustomerRow> getDatabaseCustomers(){
        return jdbcTemplate.query(
            """
                select id, full_name, phone_number, email
                from flyway_training.customers
                order by id
            """,
            (rs, rowNum) -> new DatabaseCustomerRow(
                rs.getLong("id"),
                rs.getString("full_name"),
                rs.getString("phone_number"),
                rs.getString("email")
            )
        );
    }
}