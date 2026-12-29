/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: Produto.java
Data: 22/11/2026
--------------------------------------*/
package com.sistemavendasstock.stock.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "produtos")
public class Produto
{
    @Id
    private String id;
    private String nome, descricao, codigo, categoria, unidade;
    private Integer quantidade, estoqueMinimo;
    private Boolean ativo;
    private LocalDateTime dataCriacao, dataAtualizacao;

    public Produto()
    {

    }

    public Produto(String nome, String descricao, String codigo, String categoria, String unidade, 
    Integer quantidade, Integer estoqueMinimo,Boolean ativo)
    {
        this.nome = nome;
        this.descricao = descricao;
        this.codigo = codigo;
        this.categoria = categoria;
        this.unidade = unidade;
        this.quantidade = quantidade;
        this.estoqueMinimo = estoqueMinimo;
        this.ativo = ativo;
    }

    // getters
    public String getId()
    {
        return id;
    }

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

    public LocalDateTime getDataCriacao()
    {
        return dataCriacao;
    }

    public LocalDateTime getDataAtualizacao()
    {
        return dataAtualizacao;
    }

    // Setters
    public void setId(String id)
    {
        this.id = id;
    }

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

    public void setDataCriacao(LocalDateTime dataCriacao)
    {
        this.dataCriacao = dataCriacao;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao)
    {
        this.dataAtualizacao = dataAtualizacao;
    }
}
