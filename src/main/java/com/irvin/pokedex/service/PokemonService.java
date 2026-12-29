package com.irvin.pokedex.service;

import com.irvin.pokedex.dto.PokemonRequest;
import com.irvin.pokedex.dto.PokemonResponse;
import com.irvin.pokedex.entity.Entrenador;
import com.irvin.pokedex.entity.Pokemon;
import com.irvin.pokedex.exception.DatosInvalidosException;
import com.irvin.pokedex.exception.RecursoNoEncontradoException;
import com.irvin.pokedex.repository.EntrenadorRepository;
import com.irvin.pokedex.repository.PokemonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    public PokemonService(PokemonRepository pokemonRepository,
                          EntrenadorRepository entrenadorRepository) {
        this.pokemonRepository = pokemonRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    @Transactional(readOnly = true)
    public List<PokemonResponse> listar() {
        return pokemonRepository.findAllByOrderByIdAsc()
                .stream()
                .map(PokemonResponse::desde)
                .toList();
    }

    @Transactional
    public PokemonResponse registrar(PokemonRequest datos) {
        String tipo = datos.tipo().trim();
        String tipoSecundario = limpiar(datos.tipoSecundario());

        if (tipo.equalsIgnoreCase(tipoSecundario)) {
            throw new DatosInvalidosException("Los dos tipos no pueden ser iguales");
        }

        Entrenador entrenador = entrenadorRepository.findById(datos.entrenadorId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el entrenador con id " + datos.entrenadorId()));

        int hpMax = datos.hpMax() == null ? 100 : datos.hpMax();

        Pokemon pokemon = new Pokemon();
        pokemon.setNombre(datos.nombre().trim());
        pokemon.setTipo(tipo);
        pokemon.setTipoSecundario(tipoSecundario);
        pokemon.setNivel(datos.nivel());
        pokemon.setHp(hpMax);
        pokemon.setHpMax(hpMax);
        pokemon.setFechaCaptura(datos.fechaCaptura());
        pokemon.setImagen(limpiar(datos.imagen()));
        pokemon.setDescripcion(limpiar(datos.descripcion()));
        pokemon.setEntrenador(entrenador);

        return PokemonResponse.desde(pokemonRepository.save(pokemon));
    }

        @Transactional
    public PokemonResponse actualizarNivel(Long id, Integer nivel) {
        Pokemon pokemon = pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el Pokémon con id " + id));

        pokemon.setNivel(nivel);
        return PokemonResponse.desde(pokemon);
    }

        @Transactional
    public void eliminar(Long id) {
        Pokemon pokemon = pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el Pokémon con id " + id));

        pokemonRepository.delete(pokemon);
    }

    private String limpiar(String texto) {
        return texto == null || texto.isBlank() ? null : texto.trim();
    }
}