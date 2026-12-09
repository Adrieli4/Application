package org.example.continuation.service;

import org.example.continuation.model.Pokemon;
import org.example.continuation.model.Type;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonService {
    private final List<Pokemon> pokemonList=List.of(
            new Pokemon("Pikachu", Type.ELECTRIC, 100),
            new Pokemon("Charmander", Type.FIRE, 95),
            new Pokemon("Squirtle", Type.WATER, 105),
            new Pokemon("Bulbasaur", Type.GRASS, 100),
            new Pokemon("Eevee", Type.NORMAL, 110)
    );

    public List<Pokemon> findAllPokemon(){
        return pokemonList;
    }

    public Optional<Pokemon> findByName(String name){
        return pokemonList.stream().filter(pokemon -> pokemon.getName().equalsIgnoreCase(name)).findFirst();
    }

    public List<Pokemon> findByType(Type type){
        return pokemonList.stream().filter(pokemon -> pokemon.getType().equals(type)).toList();
    }
}
