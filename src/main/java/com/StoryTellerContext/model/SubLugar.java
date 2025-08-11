package com.StoryTellerContext.model;

import java.util.List;

public record SubLugar(
    Integer id,
    String descripcion,
    List<String> acontecimientosImportantes,
    List<Integer> personajes
) {

}
