package com.irvin.pokedex.service;

import com.irvin.pokedex.dto.EntrenadorResponse;
import com.irvin.pokedex.repository.EntrenadorRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public EntrenadorService(EntrenadorRepository entrenadorRepository) {
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<EntrenadorResponse> listar() {
        return entrenadorRepository.findAll(Sort.by("id"))
                .stream()
                .map(EntrenadorResponse::desde)
                .toList();
    }
}