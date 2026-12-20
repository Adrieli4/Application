package org.example.continuation.controller;

import jakarta.validation.Valid;
import org.example.continuation.form.PokemonForm;
import org.example.continuation.model.Pokemon;
import org.example.continuation.model.Type;
import org.example.continuation.service.PokemonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pokemon")
public class  PokemonPageController {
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

        return "type";
    }

    @PostMapping
    public String createPokemon(@Valid @ModelAttribute("pokemonForm") PokemonForm pokemonForm,
                                BindingResult bindingResult, Model model){
        if (bindingResult.hasErrors()){
            //addFormMetadata är till för om input är felaktig, man kvarstår i form sidan tills man fyller i rätt och sedan sparas den nya entiteten
            return "form";
        }

        Pokemon savedPokemon=pokemonService.create(pokemonForm);
        return "redirect:/pokemon/name/" + savedPokemon.getName();
    }

    @GetMapping("/new")
    public String showForm(Model model){
        model.addAttribute("pokemonForm", new PokemonForm());
        return "form";
    }
}
