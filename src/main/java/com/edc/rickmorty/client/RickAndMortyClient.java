package com.edc.rickmorty.client;

import com.edc.rickmorty.exception.ExternalApiException;
import com.edc.rickmorty.model.Character;
import com.edc.rickmorty.model.CharacterResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
public class RickAndMortyClient {

    private final WebClient webClient;

    public RickAndMortyClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public CharacterResponse getAllCharacters() {
        try {
            return webClient.get()
                    .uri("/character")
                    .retrieve()
                    .bodyToMono(CharacterResponse.class)
                    .block();
        } catch (WebClientResponseException ex) {
            throw new ExternalApiException("Error al consumir API externa");
        }
    }

    public Character getCharacterById(Long id) {
        try {
            return webClient.get()
                    .uri("/character/{id}", id)
                    .retrieve()
                    .bodyToMono(Character.class)
                    .block();
        } catch (WebClientResponseException.NotFound ex) {
            throw new ExternalApiException("Personaje no encontrado");
        } catch (WebClientResponseException ex) {
            throw new ExternalApiException("Error al consumir API externa");
        }
    }

    // NUEVO MÉTODO - Búsqueda por nombre
    public CharacterResponse searchCharactersByName(String name) {
        try {
            return webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/character")
                            .queryParam("name", name)
                            .build())
                    .retrieve()
                    .bodyToMono(CharacterResponse.class)
                    .block();
        } catch (WebClientResponseException.NotFound ex) {
            throw new ExternalApiException("No se encontraron personajes con ese nombre");
        } catch (WebClientResponseException ex) {
            throw new ExternalApiException("Error al consumir API externa");
        }
    }
}