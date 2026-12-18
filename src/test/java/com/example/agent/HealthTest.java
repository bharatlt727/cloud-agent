package com.example.agent;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HealthTest {
    @Test
    void healthIsOk() {
        AgentController c = new AgentController(new AgentService());
        assertEquals("ok", c.health().get("status"));
    }
}
