package com.StoryTellerContext.entities;

import java.util.List;

import org.springframework.data.annotation.Id;

public record PersonajeEntity(
    @Id
    String id,  
    String nombre,
    int edad,
    String checkPoint,
    String historia,
    String motivacion,
    String objetivo,
    List<String> CaracteristicasFisicas,
    List<String> CaracteristicasPsicologicas,
    List<String> relaciones,
    List<String> habilidades,
    List<String> recuerdos,
    List<Integer> objetos
) {

}
