package com.luizCarlos.produto.CRUD.repository;

import com.luizCarlos.produto.CRUD.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
