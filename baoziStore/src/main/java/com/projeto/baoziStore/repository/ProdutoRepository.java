package com.projeto.baoziStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto.baoziStore.model.Produto;

public interface ProdutoRepository extends JpaRepository <Produto, Long> {

}
