package com.example.agent;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AgentServiceTest {
    private final AgentService agent = new AgentService();

    @Test
    void addsNumbers() {
        assertEquals("5", agent.chat("2 + 3"));
    }

    @Test
    void multipliesNumbers() {
        assertEquals("84", agent.chat("what is 12 * 7"));
    }

    @Test
    void handlesDivideByZero() {
        assertEquals("I can't divide by zero.", agent.chat("5 / 0"));
    }

    @Test
    void tellsTime() {
        assertTrue(agent.chat("what time is it").contains("UTC"));
    }
}
