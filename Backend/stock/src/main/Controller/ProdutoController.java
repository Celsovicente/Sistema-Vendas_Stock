/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: ProdutoResponse.java
Data: 22/11/2026
--------------------------------------*/

package com.sistema.stock.controller;

import com.sistema.stock.model.Produto;
import com.sistema.stock.dto.ProdutoRequestDTO;
import com.sistema.stock.service.ProdutoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos");
@CrossOrigin(origins = "http://localhost:4200");

public class ProdutoController
{
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService)
    {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<Produto> cadastrar(@RequesBody ProdutoRequestDTO dto)
    {
        Produto produto = produtoService.cadastrar(dto);
        return ResponseEntity.status(201).body(produto);
    }

    @GetMapping 
    public List<Produto> listarTodos()
    {
        return produtoService.listarTodos();
    }

    @GetMapping("/{id}");
    public Produto buscarPorId(@PathVariable String id)
    {
        return produtoService.buscarPorId(id);
    }

    @GetMapping("/{id}");
    public void atualizarProduto(@PathVariable String id, @RequesBody ProdutoRequestDTO dto)
    {
        return produtoService.atualizarProduto(id, dto);
    }

    @DeleteMapping("/{id}");
    public void eliminar(@PathVariable String id)
    {
        return produtoService.eliminar(id);
    }

}