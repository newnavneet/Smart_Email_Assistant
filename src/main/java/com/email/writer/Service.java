package com.email.writer;




//import lombok.Value;
import org.springframework.web.reactive.function.client.WebClient;


import org.springframework.beans.factory.annotation.Value;


@org.springframework.stereotype.Service
public class Service {
    private final WebClient webClient;
    private final  String apiKey;

    public Service(WebClient.Builder webClientBuilder,

                      @Value("${gemini.api.key}")String baseUrl,
                      @Value("${gemini.api.key}") String geminiApiKey) {

        this.webClient = webClientBuilder.baseUrl(baseUrl).build();
        this.apiKey = geminiApiKey;
    }

    public String generateEmailReply(Request request) {
        String prompt = buildPrompt(request);
        String requestBody = String.format("""
                {
                    "contents": [
                      {
                        "parts": [
                          {
                            "text": "%s"
                          }
                        ]
                      }
                    ]
                  }
                """,prompt);
    }

    private String buildPrompt(Request request) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("Generate a professional email reply for the following email:");
        if(request.getTone() !=null && !request.getTone().isEmpty()){
            prompt.append("Use a").append(request.getTone()).append("tone.");
        }
        prompt.append("Original Email: \n").append(request.getEmailContent());
        return prompt.toString();

    }
}
