package com.projeto.baoziStore.controller;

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

import com.projeto.baoziStore.model.Cliente;
import com.projeto.baoziStore.repository.ClienteRepository;

@RestController
@RequestMapping(("/clientes"))
public class ClienteController {
	private ClienteRepository clienteRepository;
	ClienteController(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}
	
	// CREATE
	@PostMapping
	public ResponseEntity<String> cadastrar(@RequestBody Cliente cliente) {
		clienteRepository.save(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body("Cliente cadastrado");
	}
	
	// READ
	@GetMapping(path = {"/{id}"})
	public ResponseEntity<?> findByID(@PathVariable long id) {
		return clienteRepository.findById(id).map(cliente -> ResponseEntity.ok().<Object>body(cliente))
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse cliente não foi encontrado no Banco de Dados"));
	}
	
	// UPDATE
	@PutMapping(value = "/{id}")
	public ResponseEntity<String> update(@PathVariable("id")long id, @RequestBody Cliente cliente){
		return clienteRepository.findById(id).map(dadosCliente -> {
			
			if(cliente.getNome() != null) {
				dadosCliente.setNome(cliente.getNome());
			}
			if(cliente.getDataCadastro() != null) {
				dadosCliente.setDataCadastro(cliente.getDataCadastro());
			}
			
			clienteRepository.save(dadosCliente);
			return ResponseEntity.ok().body("Cliente atualizado");
			
		}).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse cliente não foi encontrado no Banco de Dados"));
	}
	
	//DELETE
	@DeleteMapping(path = {"/{id}"})
	public ResponseEntity<String> delete(@PathVariable long id) {
		return clienteRepository.findById(id).map(cliente -> {
			clienteRepository.deleteById(id);
			return ResponseEntity.ok().body("Cliente Deletado");
			
		}).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse cliente não foi encontrado no Banco de Dados"));
	}
	
	// GET ALL 
	@GetMapping
	public List<?> findAll() {
		return clienteRepository.findAll();
	}
	
}
	
	
	

