package com.StoryTellerContext.service;

import java.util.List;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StoryTellerContext.entities.PersonajeEntity;
import com.StoryTellerContext.model.Personaje;
import com.StoryTellerContext.repository.CharacterRepository;
import com.StoryTellerContext.util.PersonajeMapper;

@Service
public class PersonajeService {

    @Autowired
    private final CharacterRepository characterRepository;

    public PersonajeService(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    @Tool
    public String createCharacter(Personaje personaje) {
        PersonajeEntity entity = PersonajeMapper.toEntity(personaje);
        characterRepository.crearPersonaje(entity);
        return String.format("Personaje creado: %s", personaje.nombre());
    }

    @Tool
    public List<PersonajeEntity> getAllCharacters() {
        return characterRepository.obtenerTodosLosPersonajes();
    }

    @Tool
    public PersonajeEntity getCharacterByName(String nombre) {
        return characterRepository.obtenerPersonajePorNombre(nombre);
    }

    @Tool
    public String updateCharacter(String id, Personaje personaje) {
        PersonajeEntity entity = PersonajeMapper.toEntity(personaje, id);
        characterRepository.crearPersonaje(entity);
        return String.format("Personaje actualizado: %s", personaje.nombre());
    }
    
    @Tool
    public String getCharacterObjectsCount(String nombre) {
        PersonajeEntity personaje = characterRepository.obtenerPersonajePorNombre(nombre);
        if (personaje != null) {
            int objetosCount = personaje.objetos() != null ? personaje.objetos().size() : 0;
            return String.format("El personaje %s tiene %d objeto(s): %s", 
                               personaje.nombre(), objetosCount, 
                               personaje.objetos() != null ? personaje.objetos().toString() : "ninguno");
        } else {
            return String.format("No se encontró personaje con nombre: %s", nombre);
        }
    }
}
