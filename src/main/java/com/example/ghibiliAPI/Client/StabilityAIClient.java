package com.example.ghibiliAPI.Client;

// 1. Import the FeignConfig class we just built

import com.example.ghibiliAPI.DTO.TextImageRequest;
import com.example.ghibiliAPI.config.feignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(
        name = "stabilityAlClient",
        // 2. FIXED: Use curly braces {} for Spring properties, not $( ]
        url = "${stability.api.base-url}",
        // 3. FIXED: Point to your actual project's configuration class
        configuration = feignConfig.class
)
public interface StabilityAIClient {

    // You will add your API calling methods here next!
    @PostMapping(
            value = "/v1/generation/{engine_id}/text-to-image",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            headers = {"Accept=image/png"}
    )
    byte[] generateImageFromText(
            @RequestHeader("Authorization") String authorizationHeader,
            @PathVariable("engine_id") String engineId,
            @RequestBody TextImageRequest requestBody

    );

    @PostMapping(
            value = "/v1/generation/{engine_id}/image-to-image",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            headers = {"Accept=image/png"}
    )
    byte[] generateImageFromImage(
            @RequestHeader("Authorization") String authorizationHeader,
            @PathVariable("engine_id") String engineId,
            @RequestPart("init_image") MultipartFile initImage,
            @RequestPart("text_prompts[0][text]") String textPrompt,
            @RequestPart("style_preset") String stylePreset);

}





