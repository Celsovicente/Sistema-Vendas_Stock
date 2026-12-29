package com.sistemavendasstock.vendas.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.sistemavendasstock.vendas.model.enuns.EstadoPagamento;
import com.sistemavendasstock.vendas.model.enuns.FormaPagamento;
import java.time.LocalDateTime;

@Document("pagamento")
public class Pagamento 
{
    @Id
    public String id;
    public String vendaId, referencia;
    public Double valor;
    public FormaPagamento formaPagamento;
    public EstadoPagamento estado;
    public LocalDateTime dataPagamento;

    public Pagamento(){}

    public Pagamento(String id, String vendaId, Double valor, FormaPagamento formaPagamento, 
        EstadoPagamento estado, String referencia, LocalDateTime dataPagamento)
    {
        this.id = id;
        this.vendaId = vendaId; 
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.estado = estado;
        this.referencia = referencia;
        this.dataPagamento = dataPagamento;
    }

    public String getId() 
    {
        return id;
    }

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getVendaId() 
    {
        return vendaId;
    }

    public void setVendaId(String vendaId) 
    {
        this.vendaId = vendaId;
    }

    public String getReferencia() 
    {
        return referencia;
    }

    public void setReferencia(String referencia) 
    {
        this.referencia = referencia;
    }

    public Double getValor() 
    {
        return valor;
    }

    public void setValor(Double valor) 
    {
        this.valor = valor;
    }

    public FormaPagamento getFormaPagamento() 
    {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) 
    {
        this.formaPagamento = formaPagamento;
    }

    public EstadoPagamento getEstado() 
    {
        return estado;
    }

    public void setEstado(EstadoPagamento estado) 
    {
        this.estado = estado;
    }

    public LocalDateTime getDataPagamento() 
    {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDateTime dataPagamento) 
    {
        this.dataPagamento = dataPagamento;
    }
}
