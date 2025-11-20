package com.luizCarlos.produto.CRUD.service.Impl;

import com.luizCarlos.produto.CRUD.model.Produto;
import com.luizCarlos.produto.CRUD.repository.ProdutoRepository;
import com.luizCarlos.produto.CRUD.service.ProdutoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoServiceImpl(ProdutoRepository repository) {
        this.repository = repository;
    }
    @Override
    public Produto salvar(Produto produto) {
        return repository.save(produto);
    }

    @Override
    public Optional<Produto> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    @Override
    public void atualizar(Long id, Produto produto) {

    }


    @Override
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
