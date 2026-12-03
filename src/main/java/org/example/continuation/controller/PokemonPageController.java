package org.example.continuation.controller;

import org.example.continuation.service.PokemonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/pokemon")
public class PokemonPageController {
    private final PokemonService pokemonService;

    public PokemonPageController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping
    public String listPokemon(Model model){
        model.addAttribute("pageTitle", "Pokedex");
        model.addAttribute("pokemon", pokemonService.findAllPokemon());

        return "list";
    }
}
