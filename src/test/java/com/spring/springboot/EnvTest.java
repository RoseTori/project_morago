package com.spring.springboot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EnvTest {

    @Value("${db_url}")
    private String dbUrl;

    @Test
    void printEnv() {
        System.out.println("DB_URL: " + dbUrl);
        System.out.println("All env vars: " + System.getenv());
    }
}
