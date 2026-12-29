package com.irvin.pokedex.dto;

import jakarta.validation.constraints.*;

public record NivelRequest(
        @NotNull(message = "El nivel es obligatorio")
        @Min(value = 1, message = "El nivel mínimo es 1")
        @Max(value = 100, message = "El nivel máximo es 100")
        Integer nivel
) {
}