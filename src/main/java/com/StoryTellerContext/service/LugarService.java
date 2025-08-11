package com.StoryTellerContext.service;

import java.util.List;
import java.util.Optional;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StoryTellerContext.entities.LugarEntity;
import com.StoryTellerContext.entities.SubLugarEntity;
import com.StoryTellerContext.model.Lugar;
import com.StoryTellerContext.repository.LugarRepository;
import com.StoryTellerContext.util.LugarMapper;

@Service
public class LugarService {

    @Autowired
    private final LugarRepository lugarRepository;

    public LugarService(LugarRepository lugarRepository) {
        this.lugarRepository = lugarRepository;
    }

    @Tool
    public String createLugar(Lugar lugar) {
        LugarEntity entity = LugarMapper.toLugarEntity(lugar);
        lugarRepository.crearLugar(entity);
        int subLugaresCount = lugar.subLugares() != null ? lugar.subLugares().size() : 0;
        int eventosCount = lugar.acontecimientosImportantes() != null ? lugar.acontecimientosImportantes().size() : 0;
        return String.format("Lugar creado: %s. Contiene %d sub-lugares y %d acontecimientos importantes", 
                           lugar.descripcion(), subLugaresCount, eventosCount);
    }

    @Tool
    public List<LugarEntity> getAllLugares() {
        return lugarRepository.obtenerTodosLosLugares();
    }

    @Tool
    public String getLugarById(String id) {
        Optional<LugarEntity> lugar = lugarRepository.obtenerLugarPorId(id);
        if (lugar.isPresent()) {
            LugarEntity entity = lugar.get();
            int subLugaresCount = entity.subLugares() != null ? entity.subLugares().size() : 0;
            int eventosCount = entity.acontecimientosImportantes() != null ? entity.acontecimientosImportantes().size() : 0;
            
            StringBuilder subLugaresInfo = new StringBuilder();
            if (entity.subLugares() != null && !entity.subLugares().isEmpty()) {
                subLugaresInfo.append(" Sub-lugares: ");
                for (SubLugarEntity sub : entity.subLugares()) {
                    int personajesCount = sub.personajes() != null ? sub.personajes().size() : 0;
                    subLugaresInfo.append(String.format("[ID:%d - %s (%d personajes)] ", 
                                        sub.id(), sub.descripcion(), personajesCount));
                }
            }
            
            return String.format("Lugar encontrado: %s. %d sub-lugares, %d acontecimientos importantes.%s", 
                               entity.descripcion(), subLugaresCount, eventosCount, subLugaresInfo.toString());
        } else {
            return String.format("No se encontró lugar con ID: %s", id);
        }
    }

    @Tool
    public List<LugarEntity> getLugaresByPersonaje(Integer personajeId) {
        return lugarRepository.obtenerLugaresPorPersonaje(personajeId);
    }

    @Tool
    public String updateLugar(String id, Lugar lugar) {
        Optional<LugarEntity> existingLugar = lugarRepository.obtenerLugarPorId(id);
        if (existingLugar.isPresent()) {
            LugarEntity entity = LugarMapper.toLugarEntity(lugar, id);
            lugarRepository.crearLugar(entity);
            return String.format("Lugar actualizado exitosamente: %s", lugar.descripcion());
        } else {
            return String.format("Error: No se encontró lugar con ID: %s", id);
        }
    }
    
    @Tool
    public String deleteLugar(String id) {
        Optional<LugarEntity> existingLugar = lugarRepository.obtenerLugarPorId(id);
        if (existingLugar.isPresent()) {
            boolean deleted = lugarRepository.eliminarLugar(id);
            if (deleted) {
                return String.format("Lugar eliminado exitosamente. ID: %s", id);
            } else {
                return String.format("Error al eliminar lugar con ID: %s", id);
            }
        } else {
            return String.format("Error: No se encontró lugar con ID: %s", id);
        }
    }

    @Tool
    public String getPersonajeLocations(Integer personajeId) {
        List<LugarEntity> lugares = lugarRepository.obtenerLugaresPorPersonaje(personajeId);
        return String.format("El personaje con ID %d está/estuvo en %d lugar(es)", 
                           personajeId, lugares.size());
    }

    @Tool
    public String getSubLugarInfo(Integer subLugarId) {
        List<LugarEntity> lugaresConSubLugar = lugarRepository.obtenerLugaresPorSubLugar(subLugarId);
        if (!lugaresConSubLugar.isEmpty()) {
            LugarEntity lugarPrincipal = lugaresConSubLugar.get(0);
            SubLugarEntity subLugar = lugarPrincipal.subLugares().stream()
                .filter(sub -> sub.id().equals(subLugarId))
                .findFirst()
                .orElse(null);
            
            if (subLugar != null) {
                int personajesCount = subLugar.personajes() != null ? subLugar.personajes().size() : 0;
                int eventosCount = subLugar.acontecimientosImportantes() != null ? subLugar.acontecimientosImportantes().size() : 0;
                return String.format("SubLugar ID %d: %s. %d personajes, %d acontecimientos. Pertenece a: %s", 
                                   subLugar.id(), subLugar.descripcion(), personajesCount, 
                                   eventosCount, lugarPrincipal.descripcion());
            }
        }
        return String.format("No se encontró sub-lugar con ID: %d", subLugarId);
    }
}
