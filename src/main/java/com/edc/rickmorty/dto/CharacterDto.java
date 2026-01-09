package com.edc.rickmorty.dto;

import com.edc.rickmorty.model.Character;

public class CharacterDto {

    private Long id;
    private String name;
    private String status;
    private String species;
    private String type;
    private String gender;
    private Character.Origin origin;
    private Character.Location location;
    private String image;

    public CharacterDto() {
    }

    public CharacterDto(Long id, String name, String status, String species, String type, String gender,
                        Character.Origin origin, Character.Location location, String image) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.species = species;
        this.type = type;
        this.gender = gender;
        this.origin = origin;
        this.location = location;
        this.image = image;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Character.Origin getOrigin() {
        return origin;
    }

    public void setOrigin(Character.Origin origin) {
        this.origin = origin;
    }

    public Character.Location getLocation() {
        return location;
    }

    public void setLocation(Character.Location location) {
        this.location = location;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
