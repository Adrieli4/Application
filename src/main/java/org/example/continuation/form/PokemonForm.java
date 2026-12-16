package org.example.continuation.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.example.continuation.model.Pokemon;
import org.example.continuation.model.Type;

public class PokemonForm {
    @NotBlank(message = "Ange en titel.")
    @Size(min = 5, max = 50, message = "Namnet får innehålla minst 5/högst 50 tecken.")
    private String name;

    @NotBlank(message = "Ange typen (FIRE, WATER, GRASS, NORMAL eller ELECTRIC).")
    private Type type;

    @NotBlank(message = "Ange max HP.")
    @Max(255)
    @Min(1)
    private int maxHp;

    public PokemonForm() {
    }

    public static PokemonForm from(Pokemon pokemon) {
        PokemonForm form = new PokemonForm();
        form.setName(pokemon.getName());
        form.setType(pokemon.getType());
        form.setMaxHp(pokemon.getMaxHp());
        return form;
    }

    public String getName() { return name; }
    public Type getType() { return type; }
    public int getMaxHp() { return maxHp; }

    public void setName(String name) { this.name = name; }
    public void setType(Type type) { this.type = type; }
    public void setMaxHp(int maxHp) { this.maxHp = maxHp; }
}
