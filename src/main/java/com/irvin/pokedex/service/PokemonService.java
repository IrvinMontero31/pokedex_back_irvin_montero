package com.irvin.pokedex.service;

import com.irvin.pokedex.dto.PokemonResponse;
import com.irvin.pokedex.repository.PokemonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PokemonService {

    private final PokemonRepository pokemonRepository;

    public PokemonService(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    @Transactional(readOnly = true)
    public List<PokemonResponse> listar() {
        return pokemonRepository.findAllByOrderByIdAsc()
                .stream()
                .map(PokemonResponse::desde)
                .toList();
    }
}