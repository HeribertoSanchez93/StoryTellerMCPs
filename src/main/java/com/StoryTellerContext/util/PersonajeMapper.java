package com.StoryTellerContext.util;

import java.util.UUID;

import com.StoryTellerContext.entities.PersonajeEntity;
import com.StoryTellerContext.model.Personaje;

public class PersonajeMapper {
    
    public static PersonajeEntity toEntity(Personaje personaje) {
        return new PersonajeEntity(
            UUID.randomUUID().toString(), // Generate ID for new entity
            personaje.nombre(),
            personaje.edad(),
            personaje.checkPoint(),
            personaje.historia(),
            personaje.motivacion(),
            personaje.objetivo(),
            personaje.CaracteristicasFisicas(),
            personaje.CaracteristicasPsicologicas(),
            personaje.relaciones(),
            personaje.habilidades(),
            personaje.recuerdos(),
            personaje.objetos()
        );
    }
    
    public static PersonajeEntity toEntity(Personaje personaje, String existingId) {
        return new PersonajeEntity(
            existingId, // Use existing ID for updates
            personaje.nombre(),
            personaje.edad(),
            personaje.checkPoint(),
            personaje.historia(),
            personaje.motivacion(),
            personaje.objetivo(),
            personaje.CaracteristicasFisicas(),
            personaje.CaracteristicasPsicologicas(),
            personaje.relaciones(),
            personaje.habilidades(),
            personaje.recuerdos(),
            personaje.objetos()
        );
    }
    
    public static Personaje toModel(PersonajeEntity entity) {
        return new Personaje(
            entity.nombre(),
            entity.edad(),
            entity.checkPoint(),
            entity.historia(),
            entity.motivacion(),
            entity.objetivo(),
            entity.CaracteristicasFisicas(),
            entity.CaracteristicasPsicologicas(),
            entity.relaciones(),
            entity.habilidades(),
            entity.recuerdos(),
            entity.objetos()
        );
    }
}