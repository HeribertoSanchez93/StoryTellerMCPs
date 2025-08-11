package com.StoryTellerContext.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.StoryTellerContext.entities.PersonajeEntity;
import com.StoryTellerContext.repository.Interfaces.PersonajeRepositoryInterface;

@Repository
public class CharacterRepository {

    @Autowired
    private final PersonajeRepositoryInterface personajeRepositoryInterface;

    public CharacterRepository(PersonajeRepositoryInterface personajeRepositoryInterface) {
        this.personajeRepositoryInterface = personajeRepositoryInterface;
    }

    public void crearPersonaje(PersonajeEntity personaje) {
        personajeRepositoryInterface.save(personaje);
    }

    public List<PersonajeEntity> obtenerTodosLosPersonajes() {
        return personajeRepositoryInterface.findAll();
    }
    
    public PersonajeEntity obtenerPersonajePorNombre(String nombre) {
        return personajeRepositoryInterface.findByNombre(nombre);
    }
}
