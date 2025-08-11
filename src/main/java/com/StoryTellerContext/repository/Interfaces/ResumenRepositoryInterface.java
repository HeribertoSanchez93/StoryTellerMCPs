package com.StoryTellerContext.repository.Interfaces;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.StoryTellerContext.entities.ResumenEntity;

public interface ResumenRepositoryInterface extends MongoRepository<ResumenEntity, String> {
    // Define custom query methods if needed

    public List<ResumenEntity> findByLugar(Integer lugar);
    
    public List<ResumenEntity> findByActoresContaining(Integer actorId);
}
