package org.example.continuation.controller;

import org.example.continuation.model.Pokemon;
import org.example.continuation.service.PokemonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pokemon/api")
public class PokemonApiController {
    private final PokemonService pokemonService;

    public PokemonApiController(PokemonService pokemonService){
        this.pokemonService=pokemonService;
    }

    @GetMapping
    public List<Pokemon> getAllPokemon(){
        return pokemonService.findAllPokemon();
    }

    @GetMapping("/{name}")
    public ResponseEntity<Pokemon> getPokemonByName(@PathVariable String name){
        return pokemonService.findByName(name).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
