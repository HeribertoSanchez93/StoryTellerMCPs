package com.StoryTellerContext.model;

import java.util.List;

public record Lugar(
    String descripcion,
    List<String> acontecimientosImportantes,
    List<SubLugar> subLugares
) {

}
