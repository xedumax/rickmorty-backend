package com.edc.rickmorty.controller;

import com.edc.rickmorty.dto.CharacterDto;
import com.edc.rickmorty.mapper.CharacterMapper;
import com.edc.rickmorty.service.CharacterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/characters")
public class CharacterController {

    private final CharacterService service;

    public CharacterController(CharacterService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CharacterDto>> getAll(@RequestParam(required = false) String name) {
        if (name != null && !name.isEmpty()) {
            // Si viene el parámetro name, buscar por nombre
            return ResponseEntity.ok(
                    service.searchByName(name)
                            .stream()
                            .map(CharacterMapper::toDto)
                            .toList()
            );
        }
        // Si no viene name, devolver todos los personajes
        return ResponseEntity.ok(
                service.getAll()
                        .stream()
                        .map(CharacterMapper::toDto)
                        .toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CharacterDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                CharacterMapper.toDto(service.getById(id))
        );
    }
}