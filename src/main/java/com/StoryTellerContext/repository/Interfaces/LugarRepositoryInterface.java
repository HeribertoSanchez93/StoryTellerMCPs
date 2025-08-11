package com.StoryTellerContext.repository.Interfaces;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.StoryTellerContext.entities.LugarEntity;

public interface LugarRepositoryInterface extends MongoRepository<LugarEntity, String> {
    // Define custom query methods if needed

    @Query("{'subLugares.personajes': ?0}")
    public List<LugarEntity> findBySubLugarPersonajesContaining(Integer personajeId);
    
    @Query("{'subLugares.id': ?0}")
    public List<LugarEntity> findBySubLugarId(Integer subLugarId);
}
