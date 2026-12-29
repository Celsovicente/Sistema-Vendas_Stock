/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: Cliente.java
Data: 29/12/2026
--------------------------------------*/
package com.sistemavendasstock.vendas.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document("cliente")
public class Cliente 
{
    @Id
    public String id;
    public String nome, telefone, email, bilhete, endereco;
    public boolean estado;
    public LocalDateTime dataCricao, dataAtualizacao;

    public Cliente(){}

    public Cliente(String id, String nome, String telefone, String email, String bilhete, String endereco, 
        boolean estado, LocalDateTime dataCriacao, LocalDateTime dataAtualizacao)
    {
        this.id = id;
        this.nome = nome; 
        this.telefone = telefone; 
        this.email = email; 
        this.bilhete = bilhete; 
        this.endereco = endereco;
        this.estado = estado;
        this.dataCricao = dataCriacao;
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

    public String getNome() 
    {
        return nome;
    }

    public void setNome(String nome) 
    {
        this.nome = nome;
    }

    public String getTelefone() 
    {
        return telefone;
    }

    public void setTelefone(String telefone) 
    {
        this.telefone = telefone;
    }

    public String getEmail() 
    {
        return email;
    }

    public void setEmail(String email) 
    {
        this.email = email;
    }

    public String getBilhete() 
    {
        return bilhete;
    }

    public void setBilhete(String bilhete) 
    {
        this.bilhete = bilhete;
    }

    public String getEndereco() 
    {
        return endereco;
    }

    public void setEndereco(String endereco) 
    {
        this.endereco = endereco;
    }

    public boolean isEstado() 
    {
        return estado;
    }

    public void setEstado(boolean estado) 
    {
        this.estado = estado;
    }

    public LocalDateTime getDataCricao() 
    {
        return dataCricao;
    }

    public void setDataCricao(LocalDateTime dataCricao) 
    {
        this.dataCricao = dataCricao;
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
