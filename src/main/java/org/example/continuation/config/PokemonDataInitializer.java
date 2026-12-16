package org.example.continuation.config;

import org.example.continuation.model.Pokemon;
import org.example.continuation.model.Type;
import org.example.continuation.repository.PokemonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class PokemonDataInitializer {
    @Bean
    CommandLineRunner seedPokemon(PokemonRepository pokemonRepository){
        return args -> {
            if (pokemonRepository.count()==0){
                Pokemon pokemon1 = new Pokemon();
                pokemon1.setName("Pikachu");
                pokemon1.setType(Type.ELECTRIC);
                pokemon1.setMaxHp(100);

                Pokemon pokemon2 = new Pokemon();
                pokemon2.setName("Charmander");
                pokemon2.setType(Type.FIRE);
                pokemon2.setMaxHp(95);

                Pokemon pokemon3 = new Pokemon();
                pokemon3.setName("Squirtle");
                pokemon3.setType(Type.WATER);
                pokemon3.setMaxHp(105);

                Pokemon pokemon4 = new Pokemon();
                pokemon4.setName("Bulbasaur");
                pokemon4.setType(Type.GRASS);
                pokemon4.setMaxHp(100);

                Pokemon pokemon5 = new Pokemon();
                pokemon5.setName("Eevee");
                pokemon5.setType(Type.NORMAL);
                pokemon5.setMaxHp(110);

                pokemonRepository.saveAll(List.of(pokemon1, pokemon2, pokemon3, pokemon4, pokemon5));
            }
        };
    }
}
