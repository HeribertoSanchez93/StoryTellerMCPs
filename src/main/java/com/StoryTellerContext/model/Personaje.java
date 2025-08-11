package com.StoryTellerContext.model;

import java.util.List;

public record Personaje(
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
