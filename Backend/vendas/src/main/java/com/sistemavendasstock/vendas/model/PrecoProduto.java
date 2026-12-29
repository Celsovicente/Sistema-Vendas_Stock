package com.sistemavendasstock.vendas.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document("preco_prouto")
public class PrecoProduto 
{
    @Id
    public String id;
    public String produtoId, nomeProduto, codigoProduto;
    public Double preco, precoAnterior;
    public boolean estado;
    public LocalDateTime dataCriacao, dataAtualizacao;

    public PrecoProduto(){}

    public PrecoProduto(String id, String produtoId, String nomeProduto, String codigoProduto,
    Double preco, Double precoAnterior, boolean estado, LocalDateTime dataCriacao, LocalDateTime dataAtualizacao)
    {
        this.id = id;
        this.produtoId = produtoId; 
        this.nomeProduto = nomeProduto; 
        this.codigoProduto = codigoProduto;
        this.preco = preco; 
        this.precoAnterior = precoAnterior;
        this.estado = estado;
        this.dataCriacao = dataCriacao; 
        this.dataAtualizacao = dataAtualizacao;
    }

    public String getId() 
    {
        return id;
    }

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getProdutoId() 
    {
        return produtoId;
    }

    public void setProdutoId(String produtoId) 
    {
        this.produtoId = produtoId;
    }

    public String getNomeProduto() 
    {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) 
    {
        this.nomeProduto = nomeProduto;
    }

    public String getCodigoProduto() 
    {
        return codigoProduto;
    }

    public void setCodigoProduto(String codigoProduto) 
    {
        this.codigoProduto = codigoProduto;
    }

    public Double getPreco() 
    {
        return preco;
    }

    public void setPreco(Double preco) 
    {
        this.preco = preco;
    }

    public Double getPrecoAnterior() 
    {
        return precoAnterior;
    }

    public void setPrecoAnterior(Double precoAnterior) 
    {
        this.precoAnterior = precoAnterior;
    }

    public boolean getEstado() 
    {
        return estado;
    }

    public void setEstado(boolean estado) 
    {
        this.estado = estado;
    }

    public LocalDateTime getDataCriacao() 
    {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) 
    {
        this.dataCriacao = dataCriacao;
    }

    public LocalDateTime getDataAtualizacao() 
    {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao) 
    {
        this.dataAtualizacao = dataAtualizacao;
    }
    
}
