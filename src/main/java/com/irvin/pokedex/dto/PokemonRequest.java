package com.irvin.pokedex.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record PokemonRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede pasar de 100 caracteres")
        String nombre,

        @NotBlank(message = "El tipo es obligatorio")
        @Size(max = 30, message = "El tipo no puede pasar de 30 caracteres")
        String tipo,

        @Size(max = 30, message = "El tipo secundario no puede pasar de 30 caracteres")
        String tipoSecundario,

        @NotNull(message = "El nivel es obligatorio")
        @Min(value = 1, message = "El nivel mínimo es 1")
        @Max(value = 100, message = "El nivel máximo es 100")
        Integer nivel,

        @Min(value = 1, message = "El HP máximo debe ser mayor que 0")
        Integer hpMax,

        @PastOrPresent(message = "La fecha de captura no puede ser futura")
        LocalDate fechaCaptura,

        @Size(max = 500, message = "La imagen no puede pasar de 500 caracteres")
        String imagen,

        @Size(max = 500, message = "La descripción no puede pasar de 500 caracteres")
        String descripcion,

        @NotNull(message = "El entrenador es obligatorio")
        Long entrenadorId
) {
}