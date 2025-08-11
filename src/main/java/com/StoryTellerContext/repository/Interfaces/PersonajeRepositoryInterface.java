package com.StoryTellerContext.repository.Interfaces;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.StoryTellerContext.entities.PersonajeEntity;

public interface PersonajeRepositoryInterface extends MongoRepository<PersonajeEntity, String> {
    // Define custom query methods if needed

    public PersonajeEntity findByNombre(String nombre);
}
