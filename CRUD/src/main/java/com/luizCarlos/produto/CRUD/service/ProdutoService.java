package com.luizCarlos.produto.CRUD.service;

import com.luizCarlos.produto.CRUD.model.Produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoService {

    Produto salvar (Produto produto);

    Optional<Produto> buscarPorId(Long id);

    List<Produto> listarTodos();

    void atualizar(Long id, Produto produto);

    void deletar(Long id);
}
