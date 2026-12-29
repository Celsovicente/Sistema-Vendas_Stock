/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: Movimento.java
Data: 29/12/2026
--------------------------------------*/
package com.sistemavendasstock.stock.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.sistemavendasstock.stock.model.enuns.TipoMovimento;
import java.time.LocalDateTime;

@Document(collection = "movimento_stock")
public class MovimentoStock
{
    @Id
    private String id;
    private String produtoId, motivo, referenciaId;
    private TipoMovimento tipo;
    private Integer quantidade, quantidadeAnterior, novaQuantidade;
    private LocalDateTime dataCriacao;

    public MovimentoStock(){}

    public MovimentoStock(String id, String produtoId, TipoMovimento tipo, String motivo, String referenciaId,
    Integer quantidade, Integer quantidadeAnterior, Integer novaQuantidade, LocalDateTime dataCriacao)
    {
        this.id = id;
        this.produtoId = produtoId; 
        this.tipo = tipo; 
        this.motivo = motivo; 
        this.referenciaId = referenciaId;
        this.quantidade = quantidade; 
        this.quantidadeAnterior = quantidadeAnterior; 
        this.novaQuantidade = novaQuantidade;
        this.dataCriacao = dataCriacao;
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

    public TipoMovimento getTipo() 
    {
        return tipo;
    }

    public void setTipo(TipoMovimento tipo) 
    {
        this.tipo = tipo;
    }

    public String getMotivo() 
    {
        return motivo;
    }

    public void setMotivo(String motivo) 
    {
        this.motivo = motivo;
    }

    public String getReferenciaId() 
    {
        return referenciaId;
    }

    public void setReferenciaId(String referenciaId) 
    {
        this.referenciaId = referenciaId;
    }

    public Integer getQuantidade() 
    {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) 
    {
        this.quantidade = quantidade;
    }

    public Integer getQuantidadeAnterior() 
    {
        return quantidadeAnterior;
    }

    public void setQuantidadeAnterior(Integer quantidadeAnterior) 
    {
        this.quantidadeAnterior = quantidadeAnterior;
    }

    public Integer getNovaQuantidade() 
    {
        return novaQuantidade;
    }

    public void setNovaQuantidade(Integer novaQuantidade) 
    {
        this.novaQuantidade = novaQuantidade;
    }

    public LocalDateTime getDataCriacao() 
    {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) 
    {
        this.dataCriacao = dataCriacao;
    } 
}