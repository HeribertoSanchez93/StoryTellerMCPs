package com.StoryTellerContext.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.StoryTellerContext.entities.ObjetoEntity;
import com.StoryTellerContext.repository.Interfaces.ObjetoRepositoryInterface;

@Repository
public class ObjetoRepository {

    @Autowired
    private final ObjetoRepositoryInterface objetoRepositoryInterface;

    public ObjetoRepository(ObjetoRepositoryInterface objetoRepositoryInterface) {
        this.objetoRepositoryInterface = objetoRepositoryInterface;
    }

    public ObjetoEntity crearObjeto(ObjetoEntity objeto) {
        return objetoRepositoryInterface.save(objeto);
    }

    public List<ObjetoEntity> obtenerTodosLosObjetos() {
        return objetoRepositoryInterface.findAll();
    }
    
    public ObjetoEntity obtenerObjetoPorNombre(String nombre) {
        return objetoRepositoryInterface.findByNombre(nombre);
    }
    
    public Optional<ObjetoEntity> obtenerObjetoPorId(String id) {
        return objetoRepositoryInterface.findById(id);
    }
    
    public List<ObjetoEntity> obtenerObjetosPorDueño(Integer dueño) {
        return objetoRepositoryInterface.findByDueño(dueño);
    }
    
    public List<ObjetoEntity> obtenerObjetosPorLugar(Integer lugarEncontrado) {
        return objetoRepositoryInterface.findByLugarEncontrado(lugarEncontrado);
    }
    
    public long contarObjetosPorDueño(Integer dueño) {
        return objetoRepositoryInterface.findByDueño(dueño).size();
    }
    
    public boolean eliminarObjeto(String id) {
        try {
            objetoRepositoryInterface.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
