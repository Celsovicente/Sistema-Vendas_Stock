/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: ProdutoRepository.java
Data: 22/11/2026
--------------------------------------*/
package com.sistema.stock.repository;

import com.sistema.stock.model.Produto;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface ProdutoRepository extends MongoRepository <Produto, String>
{
    Optional<Produto> findById(String id);

    List<Produto> findByCategoria(String categoria);
    List<Produto> findByNome(String nome);
    List<Produto> findByAtivoTrue();
}

