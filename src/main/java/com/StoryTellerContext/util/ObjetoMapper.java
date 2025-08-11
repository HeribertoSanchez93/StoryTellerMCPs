package com.StoryTellerContext.util;

import java.util.UUID;

import com.StoryTellerContext.entities.ObjetoEntity;
import com.StoryTellerContext.model.Objeto;

public class ObjetoMapper {
    
    public static ObjetoEntity toEntity(Objeto objeto) {
        return new ObjetoEntity(
            UUID.randomUUID().toString(), // Generate ID for new entity
            objeto.nombre(),
            objeto.descripcion(),
            objeto.poder(),
            objeto.dueño(),
            objeto.lugarEncontrado()
        );
    }
    
    public static ObjetoEntity toEntity(Objeto objeto, String existingId) {
        return new ObjetoEntity(
            existingId, // Use existing ID for updates
            objeto.nombre(),
            objeto.descripcion(),
            objeto.poder(),
            objeto.dueño(),
            objeto.lugarEncontrado()
        );
    }
    
    public static Objeto toModel(ObjetoEntity entity) {
        return new Objeto(
            entity.nombre(),
            entity.descripcion(),
            entity.poder(),
            entity.dueño(),
            entity.lugarEncontrado()
        );
    }
}
