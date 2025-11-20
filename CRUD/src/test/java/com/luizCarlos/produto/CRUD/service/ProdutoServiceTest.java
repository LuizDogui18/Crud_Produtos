package com.luizCarlos.produto.CRUD.service;

import com.luizCarlos.produto.CRUD.model.Produto;
import com.luizCarlos.produto.CRUD.repository.ProdutoRepository;
import com.luizCarlos.produto.CRUD.service.Impl.ProdutoServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class ProdutoServiceTest {

    @Mock
    private ProdutoRepository repository;

    @InjectMocks
    private ProdutoServiceImpl service;

    @Test
    void testarSalvar(){
        Produto produto = new Produto(null, "Shampoo", 2.90, 5, "Higiene");

        when(repository.save(produto)).thenReturn(
                new Produto(1L,"Shampoo", 2.90, 5, "Higiene")
        );
        Produto resultado = service.salvar(produto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Shampoo", resultado.getNome());

        verify(repository).save(produto);
    }

    @Test
    void testarBuscarPorId(){
        Produto produto = new Produto(1L,"Shampoo", 2.90, 5, "Higiene");
        when(repository.findById(1L)).thenReturn(Optional.of(produto));

        Optional<Produto> resultado = service.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Shampoo", resultado.get().getNome());

        verify(repository).findById(anyLong());
    }

    @Test
    void testarListarTodos(){
        List<Produto> pessoas = Arrays.asList(new Produto(1L,"Shampoo", 2.90, 5, "Higiene"),
                new Produto(2l, "Sabonete", 2.90, 5, "Higiene"));

        when(repository.findAll()).thenReturn(pessoas);

        List<Produto> resultado = service.listarTodos();

        assertEquals(2, resultado.size());
        assertEquals("Shampoo", resultado.get(0).getNome());
        assertEquals("Sabonete", resultado.get(1).getNome());

        verify(repository).findAll();
    }

    @Test
    void testarDeletar(){
        Long id = 1L;

        service.deletar(id);

        verify(repository).deleteById(id);
    }


}
