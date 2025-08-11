package com.StoryTellerContext.service;

import java.util.List;
import java.util.Optional;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StoryTellerContext.entities.ResumenEntity;
import com.StoryTellerContext.model.Resumen;
import com.StoryTellerContext.repository.ResumenRepository;
import com.StoryTellerContext.util.ResumenMapper;

@Service
public class ResumenService {

    @Autowired
    private final ResumenRepository resumenRepository;

    public ResumenService(ResumenRepository resumenRepository) {
        this.resumenRepository = resumenRepository;
    }

    @Tool
    public String createResumen(Resumen resumen) {
        ResumenEntity entity = ResumenMapper.toEntity(resumen);
        resumenRepository.crearResumen(entity);
        return String.format("Resumen de capítulo creado. Lugar ID: %d, %d actores participaron. Puntos clave: %d", 
                           resumen.lugar(), 
                           resumen.actores() != null ? resumen.actores().size() : 0,
                           resumen.puntosClave() != null ? resumen.puntosClave().size() : 0);
    }

    @Tool
    public List<ResumenEntity> getAllResumenes() {
        return resumenRepository.obtenerTodosLosResumenes();
    }

    @Tool
    public String getResumenById(String id) {
        Optional<ResumenEntity> resumen = resumenRepository.obtenerResumenPorId(id);
        if (resumen.isPresent()) {
            ResumenEntity entity = resumen.get();
            return String.format("Resumen encontrado: %s. Lugar ID: %d, Actores: %s, Puntos clave: %d, Eventos importantes: %d, Consecuencias: %d", 
                               entity.descripcionGeneral(),
                               entity.lugar(),
                               entity.actores() != null ? entity.actores().toString() : "ninguno",
                               entity.puntosClave() != null ? entity.puntosClave().size() : 0,
                               entity.eventosImportantes() != null ? entity.eventosImportantes().size() : 0,
                               entity.consecuencias() != null ? entity.consecuencias().size() : 0);
        } else {
            return String.format("No se encontró resumen con ID: %s", id);
        }
    }
    
    @Tool
    public List<ResumenEntity> getResumenesByLocation(Integer lugar) {
        return resumenRepository.obtenerResumenesPorLugar(lugar);
    }

    @Tool
    public List<ResumenEntity> getResumenesByActor(Integer actorId) {
        return resumenRepository.obtenerResumenesPorActor(actorId);
    }

    @Tool
    public String updateResumen(String id, Resumen resumen) {
        Optional<ResumenEntity> existingResumen = resumenRepository.obtenerResumenPorId(id);
        if (existingResumen.isPresent()) {
            ResumenEntity entity = ResumenMapper.toEntity(resumen, id);
            resumenRepository.crearResumen(entity);
            return String.format("Resumen actualizado exitosamente. ID: %s", id);
        } else {
            return String.format("Error: No se encontró resumen con ID: %s", id);
        }
    }
    
    @Tool
    public String deleteResumen(String id) {
        Optional<ResumenEntity> existingResumen = resumenRepository.obtenerResumenPorId(id);
        if (existingResumen.isPresent()) {
            boolean deleted = resumenRepository.eliminarResumen(id);
            if (deleted) {
                return String.format("Resumen eliminado exitosamente. ID: %s", id);
            } else {
                return String.format("Error al eliminar resumen con ID: %s", id);
            }
        } else {
            return String.format("Error: No se encontró resumen con ID: %s", id);
        }
    }

    @Tool
    public String getChapterSummaryByActor(Integer actorId) {
        List<ResumenEntity> resumenes = resumenRepository.obtenerResumenesPorActor(actorId);
        return String.format("El actor con ID %d participó en %d capítulo(s)", 
                           actorId, resumenes.size());
    }

    @Tool
    public String getChapterSummaryByLocation(Integer lugar) {
        List<ResumenEntity> resumenes = resumenRepository.obtenerResumenesPorLugar(lugar);
        return String.format("En el lugar con ID %d ocurrieron %d capítulo(s)", 
                           lugar, resumenes.size());
    }
}
