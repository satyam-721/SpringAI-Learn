package com.satyam.SpringAI.ollama;

import org.springframework.stereotype.Component;

@Component
public class OllamaShutDownHandler {

//    @PreDestroy
    public void shutdown() {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "ollama",
                    "stop",
                    "mistral:latest"
            );

            Process process = pb.start();
            process.waitFor();

            System.out.println("Mistral stopped.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}