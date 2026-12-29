/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: ProdutoResponse.java
Data: 22/11/2026
--------------------------------------*/
package com.sistemavendasstock.stock.dto;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "id",
    "nome",
    "descricao",
    "codigo",
    "categoria",
    "unidade",
    "quantidade",
    "estoqueMinimo",
    "ativo",
    "dataCriacao",
    "dataAtualizacao"
})

public record ProdutoResponseDTO(
    String id,
    String nome,
    String descricao,
    String codigo,
    String categoria,
    String unidade,
    Integer quantidade,
    Integer estoqueMinimo,
    boolean ativo,
    LocalDateTime dataCriacao,
    LocalDateTime dataAtualizacao
) {
}
