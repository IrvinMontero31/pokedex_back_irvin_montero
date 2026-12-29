package com.irvin.pokedex.dto;

import com.irvin.pokedex.entity.Pokemon;
import java.time.LocalDate;

public record PokemonResponse(
        Long id,
        String nombre,
        String tipo,
        String tipoSecundario,
        Integer nivel,
        Integer hp,
        Integer hpMax,
        LocalDate fechaCaptura,
        String imagen,
        String descripcion,
        EntrenadorResponse entrenador
) {
    public static PokemonResponse desde(Pokemon p) {
        return new PokemonResponse(
                p.getId(),
                p.getNombre(),
                p.getTipo(),
                p.getTipoSecundario(),
                p.getNivel(),
                p.getHp(),
                p.getHpMax(),
                p.getFechaCaptura(),
                p.getImagen(),
                p.getDescripcion(),
                EntrenadorResponse.desde(p.getEntrenador())
        );
    }
}