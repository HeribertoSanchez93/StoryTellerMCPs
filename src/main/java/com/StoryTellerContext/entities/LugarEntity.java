package com.StoryTellerContext.entities;

import java.util.List;

import org.springframework.data.annotation.Id;

public record LugarEntity(
    @Id
    String id,
    String descripcion,
    List<String> acontecimientosImportantes,
    List<SubLugarEntity> subLugares
) {

}
