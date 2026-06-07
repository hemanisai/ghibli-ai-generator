package com.example.ghibiliAPI.Service;

import com.example.ghibiliAPI.Client.StabilityAIClient;
import com.example.ghibiliAPI.DTO.TextImageRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class GhibiliArtService { // Standard Java convention: Classes start with an uppercase letter

    private final StabilityAIClient stabilityAIClient;
    private final String apiKey;

    // FIXED: Ensured the parameter name perfectly matches the assignment
    public GhibiliArtService(StabilityAIClient stabilityAIClient, @Value("${stability.api.key}") String apiKey){
        this.stabilityAIClient = stabilityAIClient;
        this.apiKey = apiKey;
    }

    public byte[] createGhibliArt(MultipartFile image, String prompt){
        String finalPrompt = prompt + ", in the beautiful, detailed anime style of studio ghibli.";
        String engineId = "stable-diffusion-v1-6";
        String stylePreset = "anime";

        // FIXED: Replaced curly braces with parentheses, added "return", and fixed the Bearer string
        return stabilityAIClient.generateImageFromImage(
                "Bearer " + apiKey,
                engineId,
                image,
                finalPrompt,
                stylePreset
        );
    }
    public byte[]createGhibiliArtFromText(String prompt,String style){
        String finalPrompt=prompt+", in the beautiful,detailed anime style of studio ghibili.";
        String engineId="stable-diffusion-v1-6";
        String stylePreset=style.equals("general")?"anime":style.replace("_","-");
        TextImageRequest requestPayload=new TextImageRequest(finalPrompt,stylePreset);
        return stabilityAIClient.generateImageFromText(
                "Bearer " + apiKey,
                engineId,
                requestPayload
        );

    }
}