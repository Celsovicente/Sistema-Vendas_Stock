/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: ProdutoRequestDTO.java
Data: 22/11/2026
--------------------------------------*/
package com.sistemavendasstock.stock.dto;
import jakarta.validation.constraints.*;

public record ProdutoRequestDTO(
    @NotBlank(message = "O nome não pode estar vazio")
    @NotNull(message = "O nome não pode ser nulo")
    String nome,

    @NotBlank(message = "A descrição não pode estar vazia")
    @NotNull(message = "O nome não pode ser nulo")
    String descricao,

    @NotBlank(message = "O código não pode estar vazio")
    @NotNull(message = "O código não pode ser nulo")
    String codigo,

    @NotBlank(message = "A categoria não pode ser nula")
    @NotNull(message = "O nome não pode ser nulo")
    String categoria,

    @NotBlank(message = "A unidade não pode ser nula")
    @NotNull(message = "A unidade não pode ser nula")
    String unidade,

    @Positive(message = "A quantidade deve ser positiva")
    Integer quantidade,

    @Positive(message = "O estoque minimo deve ser positivo")
    Integer estoqueMinimo,

    @NotBlank(message = "A data de criação é obrigatória")
    @Pattern(
        regexp = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}$",
        message = "A data de criação deve ter o formato yyyy-MM-dd'T'HH:mm:ss"
    )
    String dataCriacao,

    @NotBlank(message = "A data de atualização é obrigatória")
    @Pattern(
        regexp = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}$",
        message = "A data de atualização deve ter o formato yyyy-MM-dd'T'HH:mm:ss"
    )
    String dataAtualizacao
) {
}
