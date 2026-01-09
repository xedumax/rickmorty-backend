package com.edc.rickmorty.service;

import com.edc.rickmorty.client.RickAndMortyClient;
import com.edc.rickmorty.model.Character;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CharacterServiceImpl implements CharacterService {

    private final RickAndMortyClient client;

    public CharacterServiceImpl(RickAndMortyClient client) {
        this.client = client;
    }

    @Override
    public List<Character> getAll() {
        return client.getAllCharacters().getResults();
    }

    @Override
    public Character getById(Long id) {
        return client.getCharacterById(id);
    }

    @Override
    public List<Character> searchByName(String name) {
        return client.searchCharactersByName(name).getResults();
    }
}