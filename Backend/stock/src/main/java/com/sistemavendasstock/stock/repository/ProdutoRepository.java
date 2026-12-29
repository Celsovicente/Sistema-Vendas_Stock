/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: ProdutoRepository.java
Data: 22/11/2026
--------------------------------------*/
package com.sistemavendasstock.stock.repository;
import com.sistemavendasstock.stock.model.Produto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.List;
import java.util.Optional;

public interface ProdutoRepository extends MongoRepository<Produto, String> 
{
    List<Produto> findByCategoria(String categoria);
    Optional<Produto> findByNome(String nome);
    List<Produto> findByUnidade(String unidade);
    List<Produto> findByDescricao(String descricao);
    Optional<Produto> findByCodigo(String codigo);
    List<Produto> findByAtivoTrue();
    boolean existsByCodigo(String codigo);
    List<Produto> findByQuantidade(Integer quantidade);

    @Query("{ '$expr': { '$lte': ['$quantidade', '$estoqueMinimo'] } }")
    List<Produto> findProdutosComStockBaixo();
}
