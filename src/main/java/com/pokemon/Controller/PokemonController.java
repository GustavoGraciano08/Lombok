package com.pokemon.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pokemon.Entity.Pokemon;
import com.pokemon.Service.PokemonService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {
	
	private final PokemonService pokemonService;
	
	public PokemonController(PokemonService pokemonService) {
		this.pokemonService = pokemonService;
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Pokemon> getPokemonControlId(@PathVariable Long id) {
		Pokemon pokemon = pokemonService.getPokemonId(id);
		if(pokemon != null) {
			return ResponseEntity.ok(pokemon);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Pokemon>> getAllPokemonControl(){
		List<Pokemon> Pokemons = pokemonService.getAllPokemon();
		return ResponseEntity.ok(Pokemons);
	}
	
	@PostMapping("/")
	public ResponseEntity<Pokemon> savePokemonControl(@RequestBody @Valid Pokemon pokemon) {
		Pokemon savePokemon = pokemonService.savePokemon(pokemon);
		return ResponseEntity.status(HttpStatus.CREATED).body(savePokemon);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Pokemon> alteraPokemonControl(@PathVariable Long id, @RequestBody @Valid Pokemon pokemon) {
		Pokemon alteraPokemon = pokemonService.alteraPokemon(id, pokemon);
		if(alteraPokemon != null) {
			return ResponseEntity.ok(pokemon);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Pokemon> deletePokemonControl(@PathVariable Long id) {
		boolean delete = pokemonService.deletePokemon(id);
		if (delete) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}
