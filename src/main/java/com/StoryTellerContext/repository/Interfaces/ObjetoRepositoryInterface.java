package com.StoryTellerContext.repository.Interfaces;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.StoryTellerContext.entities.ObjetoEntity;

public interface ObjetoRepositoryInterface extends MongoRepository<ObjetoEntity, String> {
    // Define custom query methods if needed

    public ObjetoEntity findByNombre(String nombre);
    
    public List<ObjetoEntity> findByDueño(Integer dueño);
    
    public List<ObjetoEntity> findByLugarEncontrado(Integer lugarEncontrado);
}
