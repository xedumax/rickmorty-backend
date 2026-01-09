package com.edc.rickmorty.controller;

import com.edc.rickmorty.exception.CharacterNotFoundException;
import com.edc.rickmorty.exception.GlobalExceptionHandler;
import com.edc.rickmorty.model.Character;
import com.edc.rickmorty.service.CharacterService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CharacterController.class)
@Import(GlobalExceptionHandler.class)
class CharacterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean  // ← CAMBIADO de @MockBean a @MockitoBean
    private CharacterService service;

    @Test
    void shouldReturnAllCharacters() throws Exception {
        Character c = new Character();
        c.setId(1L);
        c.setName("Rick");

        when(service.getAll()).thenReturn(List.of(c));

        mockMvc.perform(get("/api/characters"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Rick"));
    }

    @Test
    void shouldReturnCharacterById() throws Exception {
        Character c = new Character();
        c.setId(1L);
        c.setName("Morty");

        when(service.getById(1L)).thenReturn(c);

        mockMvc.perform(get("/api/characters/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Morty"));
    }

    @Test
    void shouldReturn404WhenCharacterNotFound() throws Exception {
        when(service.getById(99L))
                .thenThrow(new CharacterNotFoundException("Personaje no encontrado con id: 99"));

        mockMvc.perform(get("/api/characters/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message")
                        .value("Personaje no encontrado con id: 99"))
                .andExpect(jsonPath("$.path")
                        .value("/api/characters/99"));
    }

    @Test
    void shouldReturnCharactersByName() throws Exception {
        Character c = new Character();
        c.setId(1L);
        c.setName("Rick");

        when(service.searchByName("Rick")).thenReturn(List.of(c));

        mockMvc.perform(get("/api/characters").param("name", "Rick"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Rick"));
    }
}