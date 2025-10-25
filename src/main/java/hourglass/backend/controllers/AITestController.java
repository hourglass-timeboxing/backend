package hourglass.backend.controllers;

import hourglass.backend.aienv.PromptGenerator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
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
@RequestMapping("/api/ai-test")
@Tag(name = "AI Test", description = "API for testing AI functionality")
public class AITestController {

    private static final Logger log = LoggerFactory.getLogger(AITestController.class);

    @Autowired
    private PromptGenerator promptGenerator;

    @Operation(summary = "Generate AI Prompt", description = "Generates an AI prompt for a given user and event description")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Prompt generated successfully",
            content = @Content(schema = @Schema(implementation = String.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @GetMapping("/generate-prompt")
    public ResponseEntity<String> generatePrompt(
            @Parameter(description = "User ID", example = "1", required = true)
            @RequestParam Long userId,
            @Parameter(description = "Event prompt text", example = "Schedule a meeting tomorrow", required = true)
            @RequestParam String eventPrompt) {
        log.info("GET /api/ai-test/generate-prompt - Generating prompt for userId: {} with event: {}", userId, eventPrompt);

        String generatedPrompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        return ResponseEntity.ok(generatedPrompt);
    }
}
