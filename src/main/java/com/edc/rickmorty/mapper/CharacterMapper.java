package com.edc.rickmorty.mapper;

import com.edc.rickmorty.dto.CharacterDto;
import com.edc.rickmorty.model.Character;

public class CharacterMapper {

    private CharacterMapper() {
    }

    public static CharacterDto toDto(Character character) {
        return new CharacterDto(
                character.getId(),
                character.getName(),
                character.getStatus(),
                character.getSpecies(),
                character.getType(),
                character.getGender(),
                character.getOrigin(),
                character.getLocation(),
                character.getImage()
        );
    }
}
