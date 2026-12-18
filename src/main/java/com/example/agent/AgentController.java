package com.example.agent;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class AgentController {
    private final AgentService agent;

    public AgentController(AgentService agent) {
        this.agent = agent;
    }

    public record Query(String message) {}

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Query q) throws Exception {
        return Map.of("reply", agent.chat(q.message()));
    }
}
