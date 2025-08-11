package com.StoryTellerContext.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.StoryTellerContext.entities.ResumenEntity;
import com.StoryTellerContext.repository.Interfaces.ResumenRepositoryInterface;

@Repository
public class ResumenRepository {

    @Autowired
    private final ResumenRepositoryInterface resumenRepositoryInterface;

    public ResumenRepository(ResumenRepositoryInterface resumenRepositoryInterface) {
        this.resumenRepositoryInterface = resumenRepositoryInterface;
    }

    public ResumenEntity crearResumen(ResumenEntity resumen) {
        return resumenRepositoryInterface.save(resumen);
    }

    public List<ResumenEntity> obtenerTodosLosResumenes() {
        return resumenRepositoryInterface.findAll();
    }
    
    public Optional<ResumenEntity> obtenerResumenPorId(String id) {
        return resumenRepositoryInterface.findById(id);
    }
    
    public List<ResumenEntity> obtenerResumenesPorLugar(Integer lugar) {
        return resumenRepositoryInterface.findByLugar(lugar);
    }
    
    public List<ResumenEntity> obtenerResumenesPorActor(Integer actorId) {
        return resumenRepositoryInterface.findByActoresContaining(actorId);
    }
    
    public boolean eliminarResumen(String id) {
        try {
            resumenRepositoryInterface.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
