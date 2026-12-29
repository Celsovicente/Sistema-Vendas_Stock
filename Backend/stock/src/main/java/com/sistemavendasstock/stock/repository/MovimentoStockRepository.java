/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: MovimentoRepository.java
Data: 20/12/2026
--------------------------------------*/
package com.sistemavendasstock.stock.repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.sistemavendasstock.stock.model.MovimentoStock;
import com.sistemavendasstock.stock.model.enuns.TipoMovimento;

public interface MovimentoStockRepository extends MongoRepository<MovimentoStock, String>
{
   List<MovimentoStock> findByMotivo(String motivo);
   List<Optional> findByReferenciaId(String referenciaId);
   
   List<MovimentoStock> findByTipoMovimento(TipoMovimento tipo);
   List<Optional> findByQuantidade(Integer quantidade);
   List<Optional> findByNovaQuantidade(Integer novaQuantidade);
   List<Optional> findByQuantidadeAnterior(Integer quantidadeANterior);
   List<MovimentoStock> findByProdutoId(String produtoId);
   Boolean existexistsByProdutoId(String produtoId);
   
   List<MovimentoStock> findByPeriodo(LocalDateTime inicio, LocalDateTime fim);
   Optional<MovimentoStock> findFirstByProdutoIdOrderByDataCriacaoDesc(String produtoId);
}