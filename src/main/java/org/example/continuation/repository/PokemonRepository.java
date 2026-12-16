package org.example.continuation.repository;

import org.example.continuation.model.Pokemon;
import org.example.continuation.model.Type;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {
    Optional<Pokemon> findByName(String name);
    List<Pokemon> findAllByType(Type type);
}
