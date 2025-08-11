package com.StoryTellerContext.service;

import java.util.List;
import java.util.Optional;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StoryTellerContext.entities.ObjetoEntity;
import com.StoryTellerContext.model.Objeto;
import com.StoryTellerContext.repository.ObjetoRepository;
import com.StoryTellerContext.util.ObjetoMapper;

@Service
public class ObjetoService {

    @Autowired
    private final ObjetoRepository objetoRepository;

    public ObjetoService(ObjetoRepository objetoRepository) {
        this.objetoRepository = objetoRepository;
    }

    @Tool
    public String createObjeto(Objeto objeto) {
        ObjetoEntity entity = ObjetoMapper.toEntity(objeto);
        objetoRepository.crearObjeto(entity);
        return String.format("Objeto creado: %s con poder: %s, perteneciente a dueño ID: %d, encontrado en lugar ID: %d", 
                           objeto.nombre(), objeto.poder(), objeto.dueño(), objeto.lugarEncontrado());
    }

    @Tool
    public List<ObjetoEntity> getAllObjetos() {
        return objetoRepository.obtenerTodosLosObjetos();
    }

    @Tool
    public ObjetoEntity getObjetoByName(String nombre) {
        return objetoRepository.obtenerObjetoPorNombre(nombre);
    }
    
    @Tool
    public String getObjetoById(String id) {
        Optional<ObjetoEntity> objeto = objetoRepository.obtenerObjetoPorId(id);
        if (objeto.isPresent()) {
            ObjetoEntity entity = objeto.get();
            return String.format("Objeto encontrado: %s - %s. Poder: %s, Dueño ID: %d, Lugar encontrado ID: %d", 
                               entity.nombre(), entity.descripcion(), entity.poder(), entity.dueño(), entity.lugarEncontrado());
        } else {
            return String.format("No se encontró objeto con ID: %s", id);
        }
    }
    
    @Tool
    public List<ObjetoEntity> getObjetosByOwner(Integer dueño) {
        return objetoRepository.obtenerObjetosPorDueño(dueño);
    }

    @Tool
    public String countObjetosByOwner(Integer dueño) {
        long count = objetoRepository.contarObjetosPorDueño(dueño);
        return String.format("El dueño con ID %d tiene %d objeto(s)", dueño, count);
    }

    @Tool
    public List<ObjetoEntity> getObjetosByLocation(Integer lugarEncontrado) {
        return objetoRepository.obtenerObjetosPorLugar(lugarEncontrado);
    }

    @Tool
    public String updateObjeto(String id, Objeto objeto) {
        Optional<ObjetoEntity> existingObjeto = objetoRepository.obtenerObjetoPorId(id);
        if (existingObjeto.isPresent()) {
            ObjetoEntity entity = ObjetoMapper.toEntity(objeto, id);
            objetoRepository.crearObjeto(entity);
            return String.format("Objeto actualizado: %s", objeto.nombre());
        } else {
            return String.format("Error: No se encontró objeto con ID: %s", id);
        }
    }
    
    @Tool
    public String deleteObjeto(String id) {
        Optional<ObjetoEntity> existingObjeto = objetoRepository.obtenerObjetoPorId(id);
        if (existingObjeto.isPresent()) {
            boolean deleted = objetoRepository.eliminarObjeto(id);
            if (deleted) {
                return String.format("Objeto eliminado exitosamente. ID: %s", id);
            } else {
                return String.format("Error al eliminar objeto con ID: %s", id);
            }
        } else {
            return String.format("Error: No se encontró objeto con ID: %s", id);
        }
    }
}
