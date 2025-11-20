package com.luizCarlos.produto.CRUD.repository;

import com.luizCarlos.produto.CRUD.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}
