package com.example.ghibiliAPI.Controller;

import com.example.ghibiliAPI.DTO.TextGenerationRequest;
import com.example.ghibiliAPI.Service.GhibiliArtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins={"http://localhost:5173","http://127.0.0.1:5173"})
@RequiredArgsConstructor
public class generationController {
    private final GhibiliArtService ghibliArtService;

    @PostMapping(value = "/generate", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> generateGhibliArt(@RequestParam("image") MultipartFile image,
                                                    @RequestParam("prompt") String prompt) {
        try {
            byte[] imageBytes = ghibliArtService.createGhibliArt(image, prompt);
            return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).body(imageBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping(value = "/generate-from-text", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> generateGhibliArtFromText(@RequestBody TextGenerationRequest request) {
        try {
            // FIXED 1: Added the missing closing parenthesis ')'
            // FIXED 2: Passed the second argument (request.getStyle()) required by the service
            byte[] imageBytes = ghibliArtService.createGhibiliArtFromText(
                    request.getPrompt(),
                    request.getStyle()
            );

            // FIXED 3: Properly closed the method call before the return statement
            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_PNG)
                    .body(imageBytes);

            // FIXED 4: Properly closed the try block brace '}' before the catch block
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}
