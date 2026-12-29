/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: MovimentoStockResponseDTO.java
Data: 20/12/2026
--------------------------------------*/
package com.sistemavendasstock.stock.dto;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.sistemavendasstock.stock.model.enuns.TipoMovimento;

@JsonPropertyOrder({
    "id",
    "produtoId",
    "tipo",
    "motivo",
    "referenciaId",
    "quantidade",
    "quantidadeAnterior",
    "novaQuantidade",
    "dataCriacao"
})

public record MovimentoStockResponseDTO(
    String id,
    String produtoId,
    TipoMovimento tipo,
    String motivo,
    String referenciaId,
    Integer quantidade,
    Integer quantidadeAnterior,
    Integer novaQuantidade,
    LocalDateTime dataCriacao
) {
}
