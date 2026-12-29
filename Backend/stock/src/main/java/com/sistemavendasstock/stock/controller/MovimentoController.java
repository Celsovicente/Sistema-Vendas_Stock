
/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: MovimentoController.java
Data: 29/12/2026
--------------------------------------*/
package com.sistemavendasstock.stock.controller;
import com.sistemavendasstock.stock.dto.MovimentoStockRequestDTO;
import com.sistemavendasstock.stock.dto.MovimentoStockResponseDTO;
import com.sistemavendasstock.stock.repository.MovimentoStockRepository;
import com.sistemavendasstock.stock.service.MovimentoStockService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sistemavendasstock.stock.model.MovimentoStock;
import com.sistemavendasstock.stock.model.enuns.TipoMovimento;
import jakarta.validation.Valid;
import tools.jackson.databind.cfg.DateTimeFeature;

@RestController
@RequestMapping("/api/movimentos")
@CrossOrigin(origins = "http://localhost:4200")
public class MovimentoController 
{
    private final MovimentoStockRepository movimentoStockRepository;
    private final MovimentoStockService movimentoService;

    public MovimentoController(MovimentoStockService movimentoService, MovimentoStockRepository movimentoStockRepository) 
    {
        this.movimentoService = movimentoService;
        this.movimentoStockRepository = movimentoStockRepository;
    }

    @PostMapping
    public ResponseEntity<MovimentoStockResponseDTO> criar(@Valid @RequestBody MovimentoStockRequestDTO dados)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimentoService.criar(dados));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovimentoStockResponseDTO> atualizar(@PathVariable String id, @Valid @RequestBody MovimentoStockRequestDTO dados) 
    {
        return ResponseEntity.ok(movimentoService.atualizar(id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id)
    {
        movimentoService.eliminarMovimento(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MovimentoStockResponseDTO> procurar(@PathVariable String id)
    {
        MovimentoStock movimento = movimentoService.procurar(id);
        return ResponseEntity.ok(movimentoService.converterParaDTO(movimento));
    }


    @GetMapping
    public ResponseEntity<List<MovimentoStockResponseDTO>> listarTodos()
    {
        return ResponseEntity.ok(movimentoService.listarTodos());
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<MovimentoStockResponseDTO>> listarPorTipo(@PathVariable TipoMovimento tipo)
    {
        return ResponseEntity.ok(movimentoService.listarPorTipoMovimento(tipo));
    }

    @GetMapping("/produto/{produtoId}")
    public ResponseEntity<List<MovimentoStockResponseDTO>> listarPorProduto(@PathVariable String produtoId)
    {
        return ResponseEntity.ok(movimentoService.listarPorProduto(produtoId));
    }

    @GetMapping("/motivo")
    public ResponseEntity<List<MovimentoStockResponseDTO>> listarPorMotivo(@RequestParam String motivo)
    {
        return ResponseEntity.ok(movimentoService.listarPorMotivo(motivo));
    }

    @GetMapping("/periodo")
    public ResponseEntity<List<MovimentoStockResponseDTO>> listarPorPeriodo(@RequestParam 
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio, 
    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
     LocalDateTime fim)
    {
        return ResponseEntity.ok(movimentoService.listarPorPeriodo(inicio, fim));
    }

     @GetMapping("/produto/{produtoId}/ultimo")
    public ResponseEntity<MovimentoStockResponseDTO> consultarUltimoMovimento(@PathVariable String produtoId)
    {
        return ResponseEntity.ok(movimentoService.consultarUltimoMovimento(produtoId));
    }

    @GetMapping("/recentes")
    public ResponseEntity<List<MovimentoStockResponseDTO>> listarRecentes()
    {
        return ResponseEntity.ok(movimentoService.listarRecentes());
    }

    @GetMapping("/produto/{produtoId}/saldo")
    public ResponseEntity<Integer> calcularSaldoAtual(@PathVariable String produtoId)
    {
        return ResponseEntity.ok(movimentoService.calcularSaldoAtual(produtoId));
    }

    @PostMapping("/entrada")
    public ResponseEntity<MovimentoStockResponseDTO> registarEntrada(@RequestParam String produtoId, @RequestParam Integer quantidade,
    @RequestParam String motivo)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimentoService.registrarEntrada(produtoId, quantidade, motivo));
    }

    @PostMapping("/saida")
    public ResponseEntity<MovimentoStockResponseDTO> registarSaida(@RequestParam String produtoId,@RequestParam Integer quantidade,
    @RequestParam String motivo)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimentoService.registarSaida(produtoId, quantidade, motivo));
    }

    @PostMapping("/ajuste")
    public ResponseEntity<MovimentoStockResponseDTO> registarAjuste(@RequestParam String produtoId, @RequestParam Integer novaQuantidade,
    @RequestParam String motivo)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimentoService.registarAjuste(produtoId, novaQuantidade, motivo));
    }

    @PostMapping("/devolucao")
    public ResponseEntity<MovimentoStockResponseDTO> registarDevolucao(@RequestParam String produtoId, @RequestParam Integer quantidade,
    @RequestParam String motivo,@RequestParam String referenciaId)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimentoService.registarDevolucao(produtoId, quantidade, motivo, referenciaId));
    }

    @PostMapping("/perda")
    public ResponseEntity<MovimentoStockResponseDTO> registarPerda(@RequestParam String produtoId,@RequestParam Integer quantidade,
    @RequestParam String motivo)
    {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(movimentoService.registarPerda(produtoId, quantidade, motivo));
    }
}
