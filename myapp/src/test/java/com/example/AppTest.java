package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppRegressionTest {

    @Test
    void testFeatureOne() {
        assertEquals(2, 1 + 1, "Basic arithmetic check");
    }

    @Test
    void testFeatureTwo() {
        String message = "AzureDevOps";
        assertTrue(message.contains("Azure"));
    }
}
