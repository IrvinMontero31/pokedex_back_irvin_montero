package com.irvin.pokedex.controller;

import com.irvin.pokedex.dto.PokemonRequest;
import com.irvin.pokedex.dto.PokemonResponse;
import com.irvin.pokedex.service.PokemonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.irvin.pokedex.dto.NivelRequest;
import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping
    public List<PokemonResponse> listar() {
        return pokemonService.listar();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PokemonResponse registrar(@Valid @RequestBody PokemonRequest datos) {
        return pokemonService.registrar(datos);
    }

        @PatchMapping("/{id}/nivel")
    public PokemonResponse actualizarNivel(@PathVariable Long id,
                                           @Valid @RequestBody NivelRequest datos) {
        return pokemonService.actualizarNivel(id, datos.nivel());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        pokemonService.eliminar(id);
    }

}