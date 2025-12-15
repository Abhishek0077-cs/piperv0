package com.example.piperv0;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class jamendoservice {
    private final  jamendoconfig config;
    private final WebClient webClient = WebClient.create();

    public jamendoservice(jamendoconfig config){
      this.config= config;
    }
    public String getTracks(){

        System.out.println("client_id =" + config.getId());
        return  webClient.get().uri(uriBuilder -> uriBuilder.scheme("https")
                .host("api.jamendo.com").path("/v3.0/tracks/")
                .queryParam("client_id", config.getId())
                        .queryParam("format","json")
                .build()).retrieve()

                .onStatus(
                        status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Jamendo 4xx: " + body))
                )
                .onStatus(
                        status -> status.is5xxServerError(),
                        response -> response.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Jamendo 5xx: " + body))
                )
                .bodyToMono(String.class)
                .block();

    }
}
