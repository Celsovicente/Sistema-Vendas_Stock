/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: ProdutoController.java
Data: 22/11/2026
--------------------------------------*/
package com.sistemavendasstock.stock.controller;
import com.sistemavendasstock.stock.dto.ProdutoRequestDTO;
import com.sistemavendasstock.stock.dto.ProdutoResponseDTO;
import com.sistemavendasstock.stock.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "http://localhost:4200")
public class ProdutoController 
{

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) 
    {
        this.produtoService = produtoService;
    }

    
    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> cadastrar(@RequestBody ProdutoRequestDTO dados) 
    {
        ProdutoResponseDTO produto = produtoService.cadastrar(dados);
        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> listarTudo() 
    {
        return ResponseEntity.ok(produtoService.listarTudo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> listarPorId(@PathVariable String id) 
    {
        return ResponseEntity.ok(produtoService.listarPorId(id));
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<ProdutoResponseDTO> listarPorCodigo(@PathVariable String codigo) 
    {
        return ResponseEntity.ok(produtoService.listarPorCodigo(codigo));
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<ProdutoResponseDTO> listarPorNome(@PathVariable String nome) 
    {
        return ResponseEntity.ok(produtoService.listarPorNome(nome));
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProdutoResponseDTO>> listarPorCategoria(@PathVariable String categoria) 
    {
        return ResponseEntity.ok(produtoService.listarPorCategoria(categoria));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> atualizar(@PathVariable String id, 
        @RequestBody ProdutoRequestDTO dados) 
    {
        return ResponseEntity.ok(produtoService.atualizar(id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProduto(@PathVariable String id) 
    {
        produtoService.eliminarProduto(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<ProdutoResponseDTO> desativar(@PathVariable String id) 
    {
        return ResponseEntity.ok(produtoService.desativar(id));
    }

    @PatchMapping("/{id}/ativar")
    public ResponseEntity<ProdutoResponseDTO> ativar(@PathVariable String id) 
    {
        return ResponseEntity.ok(produtoService.ativar(id));
    }

    @GetMapping("/esgotados")
    public ResponseEntity<List<ProdutoResponseDTO>> listarEsgotados() 
    {
        return ResponseEntity.ok(produtoService.listarEsgotados());
    }

    @GetMapping("/stock-baixo")
    public ResponseEntity<List<ProdutoResponseDTO>> listarStockBaixo() 
    {
        return ResponseEntity.ok(produtoService.listarStockBaixo());
    }
}
