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
import com.projeto.baoziStore.model.Pedido;
import com.projeto.baoziStore.model.Produto;
import com.projeto.baoziStore.repository.PedidoRepository;
import com.projeto.baoziStore.repository.ProdutoRepository;

@RestController
@RequestMapping(("/pedidos"))
public class PedidoController {
	private PedidoRepository pedidoRepository;
	private ProdutoRepository produtoRepository;
	PedidoController(PedidoRepository pedidoRepository, ProdutoRepository produtoRepository){
		this.pedidoRepository = pedidoRepository;
		this.produtoRepository = produtoRepository;
	}
	
	//CREATE
	@PostMapping
	public ResponseEntity<String> salvar(@RequestBody Pedido pedido) {
		
		Long idProduto = pedido.getProduto().getId();
		
		return produtoRepository.findById(idProduto).map(produtoEstoque ->{
			
			if(produtoEstoque.getEstoque() == true) {
				pedidoRepository.save(pedido);
				return ResponseEntity.status(HttpStatus.CREATED).body("Pedido feito e salvo!");
				
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Produto indisponível no estoque");
			}
		}).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não existente"));
		
		
	}
	
	//READ
	@GetMapping(path = {"/{id}"})
	public ResponseEntity<?> findByID(@PathVariable long id) {
		return pedidoRepository.findById(id).map(pedido -> ResponseEntity.ok().<Object>body(pedido))
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse pedido não foi encontrado no Banco de Dados"));
	}
	
	// UPDATE
	@PutMapping(value = "/{id}")
	public ResponseEntity<String> update(@PathVariable("id")long id, @RequestBody Pedido pedido){
		return pedidoRepository.findById(id).map(novoProduto -> {
			
			Produto produtoEstoque = produtoRepository.findById(pedido.getProduto().getId()).orElse(null);
			
			if (produtoEstoque == null || produtoEstoque.getEstoque() == false) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Produto indisponível ou inexistente");
			}
			novoProduto.setProduto(produtoEstoque);
			
			if(pedido.getQuantidade() != null) {
					novoProduto.setQuantidade(pedido.getQuantidade());
			}
			if(pedido.getCliente() != null) {
					novoProduto.setCliente(pedido.getCliente());
			}
			
			pedidoRepository.save(novoProduto);
			return ResponseEntity.ok().body("Pedido Atualizado");
				
		}).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse pedido não existe."));
		}
		
		//DELETE
		@DeleteMapping(path = {"/{id}"})
		public ResponseEntity<String> delete(@PathVariable long id) {
			return pedidoRepository.findById(id).map(pedido -> {
				pedidoRepository.deleteById(id);
				return ResponseEntity.ok().body("Pedido Deletado");
				
			}).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pedido não encontrado"));
		}
		
		// GET ALL 
		@GetMapping
		public List<?> findAll() {
			return pedidoRepository.findAll();
		}

}
