package com.StoryTellerContext.util;

import java.util.UUID;

import com.StoryTellerContext.entities.ResumenEntity;
import com.StoryTellerContext.model.Resumen;

public class ResumenMapper {
    
    public static ResumenEntity toEntity(Resumen resumen) {
        return new ResumenEntity(
            UUID.randomUUID().toString(), // Generate ID for new entity
            resumen.descripcionGeneral(),
            resumen.lugar(),
            resumen.puntosClave(),
            resumen.eventosImportantes(),
            resumen.consecuencias(),
            resumen.actores()
        );
    }
    
    public static ResumenEntity toEntity(Resumen resumen, String existingId) {
        return new ResumenEntity(
            existingId, // Use existing ID for updates
            resumen.descripcionGeneral(),
            resumen.lugar(),
            resumen.puntosClave(),
            resumen.eventosImportantes(),
            resumen.consecuencias(),
            resumen.actores()
        );
    }
    
    public static Resumen toModel(ResumenEntity entity) {
        return new Resumen(
            entity.descripcionGeneral(),
            entity.lugar(),
            entity.puntosClave(),
            entity.eventosImportantes(),
            entity.consecuencias(),
            entity.actores()
        );
    }
}
