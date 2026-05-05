package com.pokemon.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Pokemon {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull(message = "Este campo não pode estar vazio!")
	@NotBlank
	private String nome;
	
	@NotNull(message = "Este campo não pode estar vazio!")
	@NotBlank
	private String tipo;
	
	@NotNull(message = "Este campo não pode estar vazio!")
	private int nivel;
	
	@NotNull(message = "Este campo não pode estar vazio!")
	private int hp;
	
	@NotNull(message = "Este campo não pode estar vazio!")
	@NotBlank
	private String habilidades;
	
	@NotNull(message = "Este campo não pode estar vazio!")
	@NotBlank
	private String fraqueza;
	
	@NotNull(message = "Este campo não pode estar vazio!")
	@NotBlank
	private String status;
	
	@NotNull(message = "Este campo não pode estar vazio, mas se não tiver evoluão escreva (Sem Evolução)!")
	@NotBlank
	private String evolucao;
	
	@NotNull(message = "Este campo não pode estar vazio!")
	@NotBlank
	private String cor;


}
