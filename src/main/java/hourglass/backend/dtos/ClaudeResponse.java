package hourglass.backend.dtos;

import java.util.List;

public record ClaudeResponse(
    String id,
    String type,
    String role,
    List<Content> content,
    String model,
    String stop_reason,
    Usage usage
) {
    public record Content(String type, String text) {}
    public record Usage(int input_tokens, int output_tokens) {}

    public String getTextContent() {
        if (content != null && !content.isEmpty()) {
            return content.get(0).text();
        }
        return "";
    }
}
