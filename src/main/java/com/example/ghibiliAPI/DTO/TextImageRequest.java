package com.example.ghibiliAPI.DTO;

import java.util.List;

public class TextImageRequest {

    // Outer class fields
    private List<TextPrompt> text_prompt;
    private double cfg_scale = 7;
    private int height = 512;
    private int width = 768;
    private int samples = 1;
    private int steps;
    private String style_preset;

    // 1. FIXED: Outer class constructor moved back to the outer class
    public TextImageRequest(String text, String style) {
        this.text_prompt = List.of(new TextPrompt(text));
        this.style_preset = style;
    }

    // 2. FIXED: Outer class getters moved back to the outer class
    public List<TextPrompt> getText_prompt() {
        return text_prompt;
    }

    public String getStyle_preset() {
        return style_preset;
    }

    public double getCfg_scale() {
        return cfg_scale;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public int getSamples() {
        return samples;
    }

    public int getSteps() {
        return steps;
    }

    // 3. FIXED: Single, properly scoped inner class
    public static class TextPrompt {
        private String text;

        public TextPrompt(String text) {
            this.text = text;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }
}