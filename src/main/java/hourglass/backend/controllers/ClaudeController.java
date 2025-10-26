package hourglass.backend.controllers;

import hourglass.backend.services.ClaudeApiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/claude")
@Tag(name = "Claude AI", description = "Claude AI integration - Send prompts and receive AI-generated responses")
public class ClaudeController {

    private static final Logger log = LoggerFactory.getLogger(ClaudeController.class);

    @Autowired
    private ClaudeApiService claudeApiService;

    @Operation(
        summary = "Send a prompt to Claude",
        description = "Sends a text prompt to Claude AI and returns the generated response"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Successfully received response from Claude",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ClaudePromptResponse.class),
                examples = @ExampleObject(
                    value = "{\"prompt\":\"What is the capital of France?\",\"response\":\"The capital of France is Paris.\"}"
                )
            )
        ),
        @ApiResponse(responseCode = "400", description = "Invalid request"),
        @ApiResponse(responseCode = "500", description = "Error communicating with Claude API")
    })
    @PostMapping("/prompt")
    public ResponseEntity<ClaudePromptResponse> sendPrompt(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Prompt request containing the text to send to Claude",
            required = true,
            content = @Content(
                schema = @Schema(implementation = ClaudePromptRequest.class),
                examples = @ExampleObject(
                    value = "{\"prompt\":\"What is the capital of France?\",\"maxTokens\":1024}"
                )
            )
        )
        @RequestBody ClaudePromptRequest request
    ) {
        log.info("POST /api/claude/prompt - Sending prompt to Claude: {}",
                 request.prompt().substring(0, Math.min(50, request.prompt().length())) + "...");

        String response = request.maxTokens() != null
            ? claudeApiService.sendPrompt(request.prompt(), request.maxTokens())
            : claudeApiService.sendPrompt(request.prompt());

        ClaudePromptResponse responseDTO = new ClaudePromptResponse(request.prompt(), response);
        return ResponseEntity.ok(responseDTO);
    }

    // Request/Response DTOs as nested records
    public record ClaudePromptRequest(
        String prompt,
        Integer maxTokens
    ) {}

    public record ClaudePromptResponse(
        String prompt,
        String response
    ) {}
}
