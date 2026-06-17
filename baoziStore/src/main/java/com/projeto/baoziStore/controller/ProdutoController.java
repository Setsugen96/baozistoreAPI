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

import com.projeto.baoziStore.model.Produto;
import com.projeto.baoziStore.repository.ProdutoRepository;

@RestController
@RequestMapping(("/produtos"))
public class ProdutoController {
	private ProdutoRepository produtoRepository;
	ProdutoController(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}
	
	// CREATE
	@PostMapping
	public ResponseEntity<String> salvar(@RequestBody Produto produto) {
		produtoRepository.save(produto);
		return ResponseEntity.status(HttpStatus.CREATED).body("Produto Salvo");
	}
	
	// READ
	@GetMapping(path = {"/{id}"})
	public ResponseEntity<?> findByID(@PathVariable long id) {
		return produtoRepository.findById(id).map(produto -> ResponseEntity.ok().<Object>body(produto))
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não encontrado no Estoque"));
	}
	
	// UPDATE
	@PutMapping(value = "/{id}")
	public ResponseEntity<String> update(@PathVariable("id")long id, @RequestBody Produto produto){
		return produtoRepository.findById(id).map(dadosProduto -> {
			
			if(produto.getNome() != null) {
				dadosProduto.setNome(produto.getNome());
			}
			if(produto.getPreco() != null) {
				dadosProduto.setPreco(produto.getPreco());
			}
			if(produto.getEstoque() != null) {
				dadosProduto.setEstoque(produto.getEstoque());
			}
			
			produtoRepository.save(dadosProduto);
			return ResponseEntity.ok().body("Produto Atualizado");
			
		}).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não encontrado no Estoque"));
	}
	
	//DELETE
	@DeleteMapping(path = {"/{id}"})
	public ResponseEntity<String> delete(@PathVariable long id) {
		return produtoRepository.findById(id).map(produto -> {
			produtoRepository.deleteById(id);
			return ResponseEntity.ok().body("Produto Deletado");
			
		}).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não encontrado"));
	}
	
	// GET ALL 
	@GetMapping
	public List<?> findAll() {
		return produtoRepository.findAll();
	}
	
}
	
	
	

