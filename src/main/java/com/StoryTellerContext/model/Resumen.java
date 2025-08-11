package com.StoryTellerContext.model;

import java.util.List;

public record Resumen(
    String descripcionGeneral,
    Integer lugar,
    List<String> puntosClave,
    List<String> eventosImportantes,
    List<String> consecuencias,
    List<Integer> actores
) {

}
