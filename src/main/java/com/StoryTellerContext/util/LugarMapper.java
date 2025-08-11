package com.StoryTellerContext.util;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.StoryTellerContext.entities.LugarEntity;
import com.StoryTellerContext.entities.SubLugarEntity;
import com.StoryTellerContext.model.Lugar;
import com.StoryTellerContext.model.SubLugar;

public class LugarMapper {
    
    // SubLugar mappers
    public static SubLugarEntity toSubLugarEntity(SubLugar subLugar) {
        return new SubLugarEntity(
            subLugar.id(),
            subLugar.descripcion(),
            subLugar.acontecimientosImportantes(),
            subLugar.personajes()
        );
    }
    
    public static SubLugar toSubLugarModel(SubLugarEntity entity) {
        return new SubLugar(
            entity.id(),
            entity.descripcion(),
            entity.acontecimientosImportantes(),
            entity.personajes()
        );
    }
    
    // Lugar mappers
    public static LugarEntity toLugarEntity(Lugar lugar) {
        List<SubLugarEntity> subLugaresEntity = lugar.subLugares() != null ? 
            lugar.subLugares().stream()
                .map(LugarMapper::toSubLugarEntity)
                .collect(Collectors.toList()) : null;
                
        return new LugarEntity(
            UUID.randomUUID().toString(), // Generate ID for new entity
            lugar.descripcion(),
            lugar.acontecimientosImportantes(),
            subLugaresEntity
        );
    }
    
    public static LugarEntity toLugarEntity(Lugar lugar, String existingId) {
        List<SubLugarEntity> subLugaresEntity = lugar.subLugares() != null ? 
            lugar.subLugares().stream()
                .map(LugarMapper::toSubLugarEntity)
                .collect(Collectors.toList()) : null;
                
        return new LugarEntity(
            existingId, // Use existing ID for updates
            lugar.descripcion(),
            lugar.acontecimientosImportantes(),
            subLugaresEntity
        );
    }
    
    public static Lugar toLugarModel(LugarEntity entity) {
        List<SubLugar> subLugares = entity.subLugares() != null ? 
            entity.subLugares().stream()
                .map(LugarMapper::toSubLugarModel)
                .collect(Collectors.toList()) : null;
                
        return new Lugar(
            entity.descripcion(),
            entity.acontecimientosImportantes(),
            subLugares
        );
    }
}
