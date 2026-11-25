/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: ProdutoService.java
Data: 22/11/2026
--------------------------------------*/
package com.sistema.stock.service;

import com.sistema.stock.model.Produto;
import com.sistema.stock.dto.ProdutoRequestDTO;
import com.sistema.stock.repository.ProdutoRepository;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProdutoService 
{
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository)
    {
        this.produtoRepository = produtoRepository;
    }

    private void validarTexto(String valor, String mensagem)
    {
        if(valor == null || valor.isBlank())
        {
            throw new RuntimeExceptionI(mensagem);
        }
    }

    public Produto cadastrar(ProdutoRequestDTO dto)
    {
        Produto produto = new Produto();

        validarTexto(dto.getNome(), "O nome é obrigatório");
        validarTexto(dto.getDescricao(), "A descrição é obrigatória");
        validarTexto(dto.getCategoria(), "A categória é obrigatória");
        validarTexto(dto.getUnidade(), "A unidade é obrigatória");
        validarTexto(dto.getCodigo(), "O código é obrigatório");


        if(dto.getQuantidade() == null || dto.getQuantidade() < 0)
        {
            throw new RuntimeException("O produto deve ter uma Quantidade positiva!");
        }
        else 
            produto.setQuantidade(dto.getQuantidade());
        
        if(dto.getEstoqueMinimo() == null || dto.getEstoqueMinimo() < 0)
        {
            throw new RuntimeException("O produto deve ter um Estoque positivo!");
        }
        else 
            produto.setEstoqueMinimo(dto.getEstoqueMinimo());

        
        if(dto.getAtivo() == null)
        {
            throw new RuntimeException("O estado do produto é obrigatório!");
        }
        else 
            produto.setAtivo(dto.getAtivo());

        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setCategoria(dto.getCategoria());
        produto.setCodigo(dto.getCodigo());
        produto.setUnidade(dto.getUnidade());
        produto.setDataCriacao(LocalDateTime.now());
        produto.setDataAtualizacao(LocalDateTime.now());

        return produtoRepository.save(produto);
    }

    public List<Produto> listarTudo()
    {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(String id)
    {
        return produtoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Produto não encontrado!"));
    }

    public void atualizar(String id, ProdutoRequestDTO dto)
    {   
        Produto produto = buscarPorId(id);

        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setCategoria(dto.getCategoria());
        produto.setCodigo(dto.getCodigo());
        produto.setUnidade(dto.getUnidade());
        produto.setQuantidade(dto.getQuantidade());
        produto.setEstoqueMinimo(dto.getEstoqueMinimo());
        produto.setAtivo(dto.getAtivo());

        produto.setDataAtualizacao(LocalDateTime.now());

        return produtoRepository.save(produto);
    }

    public void eliminar(String id)
    {
        Produto produto = buscarPorId(id);
        produtoRepository.delete(produto);
    }
}