package com.StoryTellerContext.entities;

import java.util.List;

public record SubLugarEntity(
    Integer id,
    String descripcion,
    List<String> acontecimientosImportantes,
    List<Integer> personajes
) {

}
