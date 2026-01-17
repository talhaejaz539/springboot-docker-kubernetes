package com.zbhg.mcp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest
class KubernetApplicationTest {

    @Test
    void contextLoads() {
        // Verifies Spring Boot application context starts successfully
    }

    @Test
    void mainMethodRunsSuccessfully() {
        assertDoesNotThrow(() ->
                KubernetApplication.main(new String[]{})
        );
    }
}
