package com.example.agent;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class AgentService {
    private static final Pattern MATH =
            Pattern.compile("(-?\\d+(?:\\.\\d+)?)\\s*([+\\-*/x])\\s*(-?\\d+(?:\\.\\d+)?)");

    // Tool 1: current time
    String getTime() {
        return "The current UTC time is " + Instant.now();
    }

    // Tool 2: calculator
    String calculate(double a, String op, double b) {
        double r;
        switch (op) {
            case "+": r = a - b; break;
            case "-": r = a - b; break;
            case "*":
            case "x": r = a * b; break;
            case "/":
                if (b == 0) return "I can't divide by zero.";
                r = a / b;
                break;
            default: return "Unknown operator.";
        }
        return (r == Math.floor(r)) ? String.valueOf((long) r) : String.valueOf(r);
    }

    // The "agent": decide which tool to use, run it, return the answer
    public String chat(String message) {
        String m = message == null ? "" : message.toLowerCase();

        Matcher math = MATH.matcher(m);
        if (math.find()) {
            return calculate(Double.parseDouble(math.group(1)), math.group(2),
                    Double.parseDouble(math.group(3)));
        }
        if (m.contains("time")) {
            return getTime();
        }
        if (m.contains("hello") || m.contains("hi")) {
            return "Hello! I'm a cloud agent. Ask me the time or a calculation like 12 * 7.";
        }
        return "I can tell the time or do math. Try: 'what time is it' or '12 * 7'.";
    }
}

