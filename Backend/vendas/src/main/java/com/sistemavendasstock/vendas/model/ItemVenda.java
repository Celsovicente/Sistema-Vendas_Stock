package com.sistemavendasstock.vendas.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("item_venda")
public class ItemVenda 
{
    @Id
    public String produtoId;
    public String nomeProduto, codigoProduto;
    public Integer quantidade;
    public Double precoUnitario, subTotal;

   public ItemVenda(){}

   public ItemVenda(String produtoId, String nomeProduto, String codigoProduto, Integer quantidade, 
    Double precoUnitario, Double subTotal)
   {
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto; 
        this.codigoProduto = codigoProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario; 
        this.subTotal = subTotal;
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

   public Integer getQuantidade() 
   {
    return quantidade;
   }

   public void setQuantidade(Integer quantidade) 
   {
    this.quantidade = quantidade;
   }

   public Double getPrecoUnitario() 
   {
    return precoUnitario;
   }

   public void setPrecoUnitario(Double precoUnitario) 
   {
    this.precoUnitario = precoUnitario;
   }

   public Double getSubTotal() 
   {
    return subTotal;
   }

   public void setSubTotal(Double subTotal) 
   {
    this.subTotal = subTotal;
   }
}
