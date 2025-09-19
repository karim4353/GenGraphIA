package com.gengraphia.generator;

import java.util.Optional;

/**
 * AI wrapper that tries to call external provider if configured, otherwise falls back to TemplateEnricher.
 */
public class AiEnricher {
    private final TemplateEnricher fallback;

    public AiEnricher(long seed){
        this.fallback = new TemplateEnricher(seed);
    }

    public String enrich(String prompt){
        String key = System.getenv("OPENAI_API_KEY"); // simple check
        String mode = Optional.ofNullable(System.getenv("AI_MODE")).orElse("template");
        if(key!=null && !key.isEmpty() && mode.equalsIgnoreCase("openai")){
            // TODO: call OpenAI / HuggingFace here. For starter, we just simulate a remote call.
            try {
                // simulate network call and response
                return "AI::" + prompt + "::(simulated)";
            } catch(Exception e){
                // on any failure, fallback
            }
        }
        // deterministic fallback
        return fallback.enrichLabel(prompt);
    }
}
