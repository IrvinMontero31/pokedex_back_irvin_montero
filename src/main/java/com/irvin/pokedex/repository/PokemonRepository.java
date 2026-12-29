package com.irvin.pokedex.repository;

import com.irvin.pokedex.entity.Pokemon;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

    @EntityGraph(attributePaths = "entrenador")
    List<Pokemon> findAllByOrderByIdAsc();
}