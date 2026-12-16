package org.example.continuation.service;

import org.example.continuation.model.Pokemon;
import org.example.continuation.model.Type;
import org.example.continuation.repository.PokemonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonService {
    private final PokemonRepository pokemonRepository;

    public PokemonService(PokemonRepository pokemonRepository){
        this.pokemonRepository=pokemonRepository;
    }

    public List<Pokemon> findAllPokemon(){
        return pokemonRepository.findAll();
    }

    public Optional<Pokemon> findByName(String name){
        return pokemonRepository.findByName(name);
    }

    public List<Pokemon> findByType(Type type){
        return pokemonRepository.findAllByType(type);
    }
}