/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: MovimentoStockRequestDTO.java
Data: 20/12/2026
--------------------------------------*/
package com.sistemavendasstock.stock.dto;
import com.sistemavendasstock.stock.model.enuns.TipoMovimento;
import jakarta.validation.constraints.*;

public record MovimentoStockRequestDTO(
    @NotBlank(message = "O id do produto não pode estar vazio")
    @NotNull(message = "O id do produto não pode ser nulo")
    String produtoId,

    @NotNull(message = "O tipo não pode ser nulo")
    TipoMovimento tipo,

    @NotBlank(message = "O motivo não pode estar vazio")
    @NotNull(message = "O motivo não pode ser nulo")
    String motivo,

    @NotBlank(message = "A categoria não pode ser nula")
    @NotNull(message = "O nome não pode ser nulo")
    String categoria,

    @NotBlank(message = "A referência do id não pode ser nula")
    @NotNull(message = "A referência não pode ser nula")
    String referenciaId,

    @Positive(message = "A quantidade deve ser positiva")
    Integer quantidade,

    @Positive(message = "A quantidade anterior deve ser positiva")
    Integer quantidadeAnterior,

    @Positive(message = "A nova quantidade deve ser positiva")
    Integer novaQuantidade,

    @NotBlank(message = "A data de criação é obrigatória")
    @Pattern(
        regexp = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}$",
        message = "A data de criação deve ter o formato yyyy-MM-dd'T'HH:mm:ss"
    )
    String dataCriacao
) {
}
