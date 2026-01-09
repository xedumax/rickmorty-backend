package com.edc.rickmorty.integration;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.reactive.function.client.WebClient;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class RickMortyIntegrationTest {

    @Test
    void shouldConsumeExternalApi() {
        WebClient client = WebClient.create("https://rickandmortyapi.com/api");

        String response = client.get()
                .uri("/character/1")
                .retrieve()
                .bodyToMono(String.class)
                .block();

        assertNotNull(response);
    }
}
