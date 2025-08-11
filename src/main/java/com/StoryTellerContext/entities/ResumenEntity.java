package com.StoryTellerContext.entities;

import java.util.List;

import org.springframework.data.annotation.Id;

public record ResumenEntity(
    @Id
    String id,
    String descripcionGeneral,
    Integer lugar,
    List<String> puntosClave,
    List<String> eventosImportantes,
    List<String> consecuencias,
    List<Integer> actores
) {

}
