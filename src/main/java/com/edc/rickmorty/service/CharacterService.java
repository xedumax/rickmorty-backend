package com.edc.rickmorty.service;

import com.edc.rickmorty.model.Character;
import java.util.List;

public interface CharacterService {

    List<Character> getAll();

    Character getById(Long id);

    List<Character> searchByName(String name);  // NUEVO MÉTODO
}