package com.pokemon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pokemon.Entity.Pokemon;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

}
