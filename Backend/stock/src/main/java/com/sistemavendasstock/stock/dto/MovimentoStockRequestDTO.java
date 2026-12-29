
/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: MovimentoStockRequestDTO.java
Data: 29/12/2026
--------------------------------------*/
package com.sistemavendasstock.stock.dto;
import com.sistemavendasstock.stock.model.enuns.TipoMovimento;
import jakarta.validation.constraints.*;
public record MovimentoStockRequestDTO(
    @NotBlank(message = "O ID do produto não pode estar vazio")
    String produtoId,

    @NotNull(message = "O tipo de movimento é obrigatório")
    TipoMovimento tipo,

    @NotBlank(message = "O motivo não pode estar vazio")
    String motivo,

    String referenciaId,

    @NotNull(message = "A quantidade é obrigatória")
    @Min(value = 0, message = "A quantidade não pode ser negativa")
    Integer quantidade
) {
}
