package com.sistemavendasstock.vendas.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.sistemavendasstock.vendas.model.enuns.EstadoVenda;
import com.sistemavendasstock.vendas.model.enuns.FormaPagamento;
import com.sistemavendasstock.vendas.model.ItemVenda;
import java.time.LocalDateTime;
import java.util.List;

@Document("venda")
public class Venda 
{
    @Id
    public String id;
    public String numeroVenda, clienteId, observacao;
    public List<ItemVenda> itens;
    public Double valorTotal;
    public FormaPagamento formaPagamento;
    public EstadoVenda estadoVenda;
    public LocalDateTime dataVenda, dataCriacao, dataAtualizacao;

    public Venda(){}

    public Venda(String id, String numeroVenda, String clienteId, List<ItemVenda> itens, Double valorTotal, 
     EstadoVenda estadoVenda, FormaPagamento formaPagamento, String observacao, LocalDateTime dataVenda, 
    LocalDateTime dataCriacao, LocalDateTime dataAtualizacao)
    {
        this.id = id;
        this.numeroVenda = numeroVenda; 
        this.clienteId = clienteId;
        this.itens = itens;
        this.valorTotal = valorTotal;
        this.estadoVenda = estadoVenda;
        this.formaPagamento = formaPagamento;
        this.observacao = observacao;
        this.dataVenda = dataVenda; 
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

    public String getNumeroVenda() 
    {
        return numeroVenda;
    }

    public void setNumeroVenda(String numeroVenda) 
    {
        this.numeroVenda = numeroVenda;
    }

    public String getClienteId() 
    {
        return clienteId;
    }

    public void setClienteId(String clienteId) 
    {
        this.clienteId = clienteId;
    }

    public String getObservacao() 
    {
        return observacao;
    }

    public void setObservacao(String observacao) 
    {
        this.observacao = observacao;
    }

    public List<ItemVenda> getItens() 
    {
        return itens;
    }

    public void setItens(List<ItemVenda> itens) 
    {
        this.itens = itens;
    }

    public Double getValorTotal() 
    {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) 
    {
        this.valorTotal = valorTotal;
    }

    public FormaPagamento getFormaPagamento() 
    {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) 
    {
        this.formaPagamento = formaPagamento;
    }

    public EstadoVenda getEstadoVenda() 
    {
        return estadoVenda;
    }

    public void setEstadoVenda(EstadoVenda estadoVenda) 
    {
        this.estadoVenda = estadoVenda;
    }

    public LocalDateTime getDataVenda() 
    {
        return dataVenda;
    }

    public void setDataVenda(LocalDateTime dataVenda) 
    {
        this.dataVenda = dataVenda;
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
