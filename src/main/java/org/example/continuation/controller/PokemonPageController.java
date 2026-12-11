package org.example.continuation.controller;

import org.example.continuation.model.Pokemon;
import org.example.continuation.model.Type;
import org.example.continuation.service.PokemonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

    @GetMapping("/name/{name}")
    public String pokemonDetails(@PathVariable String name, Model model){
        Pokemon pokemon=pokemonService.findByName(name).orElse(null);

        if (pokemon==null){
            return "not-found";
        }

        model.addAttribute("pokemon", pokemon);

        return "detail";
    }

    @GetMapping("/type/{type}")
    public String pokemonByType(@PathVariable Type type, Model model){
        model.addAttribute("selectedType", type);
        model.addAttribute("pokemon", pokemonService.findByType(type));

        if (type==null){
            return "not-found";
        }

        return "type";
    }
}
