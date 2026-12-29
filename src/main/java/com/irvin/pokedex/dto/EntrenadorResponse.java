package com.irvin.pokedex.dto;

import com.irvin.pokedex.entity.Entrenador;

public record EntrenadorResponse(
        Long id,
        String nombre,
        String ciudad,
        String imagen
) {
    public static EntrenadorResponse desde(Entrenador e) {
        return new EntrenadorResponse(e.getId(), e.getNombre(), e.getCiudad(), e.getImagen());
    }
}