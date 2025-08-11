package com.StoryTellerContext.entities;

import org.springframework.data.annotation.Id;

public record ObjetoEntity(
    @Id
    String id,
    String nombre,
    String descripcion,
    String poder,
    Integer dueño,
    Integer lugarEncontrado
) {

}
