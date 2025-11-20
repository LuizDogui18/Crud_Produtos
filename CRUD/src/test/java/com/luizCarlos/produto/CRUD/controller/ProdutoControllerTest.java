package com.luizCarlos.produto.CRUD.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.luizCarlos.produto.CRUD.model.Produto;
import com.luizCarlos.produto.CRUD.service.ProdutoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(ProdutoController.class)
public class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProdutoService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void salvarProduto() throws Exception{
        Produto produto = new Produto(1l, "Shampoo", 2.90, 5, "Higiene");
        Produto produtoSalvo = new Produto(1l, "Shampoo", 2.90, 5, "Higiene");

        when(service.salvar(any(Produto.class))).thenReturn(produtoSalvo);

        mockMvc.perform(post("/produtos")
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(objectMapper.writeValueAsString(produto))
        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Shampoo"))
                .andExpect(jsonPath("$.preco").value(2.90))
                .andExpect(jsonPath("$.quantidade").value(5))
                .andExpect(jsonPath("$.categoria").value("Higiene"));

        verify(service).salvar(any(Produto.class));


    }

    @Test
    void testarListarPessoas() throws Exception{

        List<Produto> produtos = Arrays.asList(new Produto(1L, "Shampoo", 2.90, 5, "Higiene"),
                new Produto(2l, "Sabonete", 2.90, 5, "Higiene"));

        when(service.listarTodos()).thenReturn(produtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nome").value("Shampoo"))
                .andExpect(jsonPath("$[1].nome").value("Sabonete"));
        verify(service).listarTodos();
    }

    @Test
    void buscarPorId() throws Exception {
        Produto produto = new Produto(1L, "Shampoo", 2.90, 5, "Higiene");

        when(service.buscarPorId(1L)).thenReturn(Optional.of(produto));

        mockMvc.perform(MockMvcRequestBuilders.get("/produtos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Shampoo"))
                .andExpect(jsonPath("$.preco").value(2.90))
                .andExpect(jsonPath("$.quantidade").value(5))
                .andExpect(jsonPath("$.categoria").value("Higiene"));

        verify(service).buscarPorId(1L);
    }


}
