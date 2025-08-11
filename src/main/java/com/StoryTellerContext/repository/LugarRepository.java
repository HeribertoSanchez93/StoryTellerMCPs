package com.StoryTellerContext.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.StoryTellerContext.entities.LugarEntity;
import com.StoryTellerContext.repository.Interfaces.LugarRepositoryInterface;

@Repository
public class LugarRepository {

    @Autowired
    private final LugarRepositoryInterface lugarRepositoryInterface;

    public LugarRepository(LugarRepositoryInterface lugarRepositoryInterface) {
        this.lugarRepositoryInterface = lugarRepositoryInterface;
    }

    public LugarEntity crearLugar(LugarEntity lugar) {
        return lugarRepositoryInterface.save(lugar);
    }

    public List<LugarEntity> obtenerTodosLosLugares() {
        return lugarRepositoryInterface.findAll();
    }
    
    public Optional<LugarEntity> obtenerLugarPorId(String id) {
        return lugarRepositoryInterface.findById(id);
    }
    
    public List<LugarEntity> obtenerLugaresPorPersonaje(Integer personajeId) {
        return lugarRepositoryInterface.findBySubLugarPersonajesContaining(personajeId);
    }
    
    public List<LugarEntity> obtenerLugaresPorSubLugar(Integer subLugarId) {
        return lugarRepositoryInterface.findBySubLugarId(subLugarId);
    }
    
    public boolean eliminarLugar(String id) {
        try {
            lugarRepositoryInterface.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
