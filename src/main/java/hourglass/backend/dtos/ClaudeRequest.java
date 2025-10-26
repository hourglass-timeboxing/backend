package hourglass.backend.dtos;

import java.util.List;

public record ClaudeRequest(
    String model,
    List<Message> messages,
    int max_tokens
) {
    public record Message(String role, String content) {}
}
