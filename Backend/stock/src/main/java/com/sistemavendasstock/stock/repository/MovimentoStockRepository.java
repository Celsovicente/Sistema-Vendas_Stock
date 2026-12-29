/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: MovimentoStockRepository.java
Data: 29/12/2026
--------------------------------------*/
package com.sistemavendasstock.stock.repository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.sistemavendasstock.stock.model.MovimentoStock;
import com.sistemavendasstock.stock.model.enuns.TipoMovimento;
import java.util.Optional;

public interface MovimentoStockRepository extends MongoRepository<MovimentoStock, String> 
{
    List<MovimentoStock> findByMotivo(String motivo);
    List<MovimentoStock> findByReferenciaId(String referenciaId);
    List<MovimentoStock> findByTipo(TipoMovimento tipo);
    List<MovimentoStock> findByQuantidade(Integer quantidade);
    List<MovimentoStock> findByNovaQuantidade(Integer novaQuantidade);
    List<MovimentoStock> findByQuantidadeAnterior(Integer quantidadeAnterior);
    List<MovimentoStock> findByProdutoId(String produtoId);
    boolean existsByProdutoId(String produtoId);
    Optional<MovimentoStock> findFirstByProdutoIdOrderByDataCriacaoDesc(String produtoId);
    List<MovimentoStock> findByDataCriacaoBetween(LocalDateTime inicio,LocalDateTime fim);
    List<MovimentoStock> findTop10ByOrderByDataCriacaoDesc();
    boolean existsByReferenciaId(String referenciaId);
}
