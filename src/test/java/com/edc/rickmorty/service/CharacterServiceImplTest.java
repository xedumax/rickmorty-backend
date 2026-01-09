package com.edc.rickmorty.service;

import com.edc.rickmorty.client.RickAndMortyClient;
import com.edc.rickmorty.model.Character;
import com.edc.rickmorty.model.CharacterResponse;
import com.edc.rickmorty.service.CharacterServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CharacterServiceImplTest {

    @Mock
    private RickAndMortyClient client;

    @InjectMocks
    private CharacterServiceImpl service;

    @Test
    void shouldReturnCharacterList() {
        CharacterResponse response = new CharacterResponse();

        Character c = new Character();
        c.setId(1L);
        c.setName("Rick");

        response.setResults(List.of(c));

        when(client.getAllCharacters()).thenReturn(response);

        List<Character> result = service.getAll();

        assertEquals(1, result.size());
        assertEquals("Rick", result.get(0).getName());
    }

    @Test
    void shouldThrowExceptionWhenClientFails() {
        when(client.getAllCharacters())
                .thenThrow(new RuntimeException("API error"));

        assertThrows(RuntimeException.class, () -> service.getAll());
    }
}
