package com.spj7.SPJ7.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class DatabaseSeeder {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @PostConstruct
    public void insertData() {
        jdbcTemplate.execute("INSERT INTO Person(id,first_name,last_name) VALUES(1,'Victor','Hugo')");
        jdbcTemplate.execute("INSERT INTO Person(id,first_name,last_name) VALUES(2,'Dante','Alighieri')");
        jdbcTemplate.execute("INSERT INTO Person(id,first_name,last_name) VALUES(3,'Stefan','Zweig')");
        jdbcTemplate.execute("INSERT INTO Person(id,first_name,last_name) VALUES(4,'Oscar','Wilde')");
    }
}
