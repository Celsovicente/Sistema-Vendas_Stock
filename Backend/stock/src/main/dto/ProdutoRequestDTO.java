/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: ProdutoRequestDTO.java
Data: 22/11/2026
--------------------------------------*/

package com.sistema.stock;

public class ProdutoRequestDTO
{
    private String nome, descricao, codigo, categoria, unidade;
    private Integer quantidade, estoqueMinimo;
    private Boolean ativo;

    // getters
    public String getNome()
    {
        return nome;
    }

    public String getDescricao() 
    {
        return descricao;
    }

    public String getCodigo()
    {
        return codigo;
    }

    public String getCategoria()
    {
        return categoria;
    }

    public Integer getQuantidade()
    {
        return quantidade;
    }

    public Integer getEstoqueMinimo()
    {
        return estoqueMinimo;
    }

    public String getUnidade()
    {
        return unidade;
    }

    public Boolean getAtivo()
    {
        return ativo;
    }

    // Setters
    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public void setDescricao(String descricao) 
    {
        this.descricao = descricao;
    }

    public void setCodigo(String codigo)
    {
        this.codigo = codigo;
    }

    public void setCategoria(String categoria)
    {
        this.categoria = categoria;
    }

    public void setQuantidade(Integer quantidade)
    {
        this.quantidade = quantidade;
    }

    public void setEstoqueMinimo(Integer estoqueMinimo)
    {
        this.estoqueMinimo = estoqueMinimo;
    }

    public void setUnidade(String unidade)
    {
        this.unidade = unidade; 
    }

    public void setAtivo(Boolean ativo)
    {
        this.ativo = ativo;
    }
}