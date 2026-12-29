/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: MovimentoStockService.java
Data: 29/12/2026
--------------------------------------*/
package com.sistemavendasstock.stock.service;
import com.sistemavendasstock.stock.model.MovimentoStock;
import com.sistemavendasstock.stock.model.Produto;
import com.sistemavendasstock.stock.model.enuns.TipoMovimento;
import com.sistemavendasstock.stock.dto.MovimentoStockRequestDTO;
import com.sistemavendasstock.stock.dto.MovimentoStockResponseDTO;
import com.sistemavendasstock.stock.repository.MovimentoStockRepository;
import com.sistemavendasstock.stock.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovimentoStockService 
{
    private final ProdutoService produtoService;
    private final ProdutoRepository produtoRepository;
    private final MovimentoStockRepository movimentoRepository;

    public MovimentoStockService(MovimentoStockRepository movimentoRepository, ProdutoService produtoService, ProdutoRepository produtoRepository) 
    {
        this.movimentoRepository = movimentoRepository;
        this.produtoService = produtoService;
        this.produtoRepository = produtoRepository;
    }

    public void validarDados(String dados, String mensagem) 
    {
        if (dados == null || dados.isBlank()) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensagem);
        }
    }

    public void validarTipo(TipoMovimento tipo, String mensagem) 
    {
        if (tipo == null) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensagem);
        }
    }

    public void validarQuantidade(Integer quantidade, String mensagem) 
    {
        if (quantidade == null || quantidade < 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensagem);
        }
    }

    public void validarStockDisponivel(Integer stock, Integer quantidade) 
    {
        if(stock == null || quantidade == null || stock < quantidade) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Stock insuficiente para realizar esta operação.");
        }
    }

    // CRUD
    public MovimentoStockResponseDTO criar(MovimentoStockRequestDTO dados) 
    {
        if (dados == null) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Os dados do movimento são obrigatórios.");
        }

        validarDados(dados.produtoId(), "O ID do produto é obrigatório.");
        validarTipo(dados.tipo(), "O tipo de movimento é obrigatório.");
        validarDados(dados.motivo(), "O motivo é obrigatório.");
        validarQuantidade(dados.quantidade(),
                "A quantidade não pode ser negativa.");

        if (dados.tipo() != TipoMovimento.AJUSTE && dados.quantidade() == 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"A quantidade deve ser maior que zero.");
        }

        if (dados.tipo() == TipoMovimento.DEVOLUCAO) 
        {
            validarDados(dados.referenciaId(),"A referência da devolução é obrigatória.");
        }

        Produto produto = produtoService.procurar(dados.produtoId());
        Integer quantidadeAnterior = produto.getQuantidade();

        if (quantidadeAnterior == null || quantidadeAnterior < 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"A quantidade atual do produto é inválida.");
        }

        Integer novaQuantidade;

        switch (dados.tipo()) 
        {
            case ENTRADA, DEVOLUCAO -> {
                novaQuantidade = quantidadeAnterior + dados.quantidade();
            }

            case SAIDA, PERDA -> {
                validarStockDisponivel(quantidadeAnterior, dados.quantidade());
                novaQuantidade = quantidadeAnterior - dados.quantidade();
            }

            case AJUSTE -> {
                novaQuantidade = dados.quantidade();
            }

            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Tipo de movimento inválido.");
        }

        produto.setQuantidade(novaQuantidade);
        produtoRepository.save(produto);

        MovimentoStock movimento = new MovimentoStock();

        movimento.setProdutoId(dados.produtoId());
        movimento.setTipo(dados.tipo());
        movimento.setMotivo(dados.motivo());
        movimento.setReferenciaId(dados.referenciaId());
        movimento.setQuantidade(dados.quantidade());
        movimento.setQuantidadeAnterior(quantidadeAnterior);
        movimento.setNovaQuantidade(novaQuantidade);
        movimento.setDataCriacao(LocalDateTime.now());

        return converterParaDTO(movimentoRepository.save(movimento));
    }

    public MovimentoStockResponseDTO atualizar(String id, MovimentoStockRequestDTO dados) 
    {
        MovimentoStock movimento = procurar(id);

        if (dados == null) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Os dados do movimento são obrigatórios.");
        }

        validarDados(dados.motivo(), "O motivo é obrigatório.");

    
        if (!movimento.getProdutoId().equals(dados.produtoId()) || movimento.getTipo() != dados.tipo() ||
            !movimento.getQuantidade().equals(dados.quantidade())) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Não é permitido alterar o produto, tipo ou quantidade de um movimento registado.");
        }

        movimento.setMotivo(dados.motivo());
        movimento.setReferenciaId(dados.referenciaId());
        return converterParaDTO(movimentoRepository.save(movimento));
    }

    public void eliminarMovimento(String id) 
    {
        procurar(id);
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não é permitido eliminar um movimento registado, pois ele faz parte do histórico do stock.");
    }

    // Funções Primordias
    public MovimentoStockResponseDTO registrarEntrada(String produtoId, Integer quantidade, String motivo) 
    {
        Produto produto = produtoService.procurar(produtoId);
        validarQuantidade(quantidade, "A quantidade é obrigatória.");

        if (quantidade == 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"A quantidade deve ser maior que zero.");
        }

        validarDados(motivo, "O motivo é obrigatório.");

        Integer quantidadeAnterior = produto.getQuantidade();

        if (quantidadeAnterior == null || quantidadeAnterior < 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"A quantidade atual é inválida.");
        }

        Integer novaQuantidade = quantidadeAnterior + quantidade;
        produto.setQuantidade(novaQuantidade);
        produtoRepository.save(produto);

        MovimentoStock movimento = new MovimentoStock();

        movimento.setProdutoId(produtoId);
        movimento.setTipo(TipoMovimento.ENTRADA);
        movimento.setQuantidade(quantidade);
        movimento.setQuantidadeAnterior(quantidadeAnterior);
        movimento.setNovaQuantidade(novaQuantidade);
        movimento.setMotivo(motivo);
        movimento.setDataCriacao(LocalDateTime.now());

        return converterParaDTO(movimentoRepository.save(movimento));
    }

    public MovimentoStockResponseDTO registarSaida(String produtoId, Integer quantidade, String motivo) 
    {
        Produto produto = produtoService.procurar(produtoId);
        validarQuantidade(quantidade, "A quantidade é obrigatória.");

        if (quantidade == 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"A quantidade deve ser maior que zero.");
        }

        validarDados(motivo, "O motivo é obrigatório.");

        Integer quantidadeAnterior = produto.getQuantidade();

        validarStockDisponivel(quantidadeAnterior, quantidade);

        Integer novaQuantidade = quantidadeAnterior - quantidade;

        produto.setQuantidade(novaQuantidade);
        produtoRepository.save(produto);

        MovimentoStock movimento = new MovimentoStock();

        movimento.setProdutoId(produtoId);
        movimento.setTipo(TipoMovimento.SAIDA);
        movimento.setQuantidade(quantidade);
        movimento.setQuantidadeAnterior(quantidadeAnterior);
        movimento.setNovaQuantidade(novaQuantidade);
        movimento.setMotivo(motivo);
        movimento.setDataCriacao(LocalDateTime.now());

        return converterParaDTO(movimentoRepository.save(movimento));
    }

    public MovimentoStockResponseDTO registarAjuste(String produtoId, Integer novaQuantidade, String motivo) 
    {
        Produto produto = produtoService.procurar(produtoId);

        validarQuantidade(novaQuantidade,"A nova quantidade não pode ser negativa.");
        validarDados(motivo, "O motivo é obrigatório.");

        Integer quantidadeAnterior = produto.getQuantidade();

        if (quantidadeAnterior == null || quantidadeAnterior < 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"A quantidade atual é inválida.");
        }

        produto.setQuantidade(novaQuantidade);
        produtoRepository.save(produto);

        MovimentoStock movimento = new MovimentoStock();

        movimento.setProdutoId(produtoId);
        movimento.setTipo(TipoMovimento.AJUSTE);
        movimento.setQuantidade(novaQuantidade);
        movimento.setQuantidadeAnterior(quantidadeAnterior);
        movimento.setNovaQuantidade(novaQuantidade);
        movimento.setMotivo(motivo);
        movimento.setDataCriacao(LocalDateTime.now());

        return converterParaDTO(movimentoRepository.save(movimento));
    }

    public MovimentoStockResponseDTO registarDevolucao(String produtoId, Integer quantidade, String motivo, String referenciaId) 
    {
        Produto produto = produtoService.procurar(produtoId);
        validarQuantidade(quantidade, "A quantidade é obrigatória.");

        if (quantidade == 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"A quantidade deve ser maior que zero.");
        }

        validarDados(motivo, "O motivo é obrigatório.");
        validarDados(referenciaId, "A referência é obrigatória.");

        Integer quantidadeAnterior = produto.getQuantidade();

        if (quantidadeAnterior == null || quantidadeAnterior < 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"A quantidade atual é inválida.");
        }

        Integer novaQuantidade = quantidadeAnterior + quantidade;

        produto.setQuantidade(novaQuantidade);
        produtoRepository.save(produto);

        MovimentoStock movimento = new MovimentoStock();

        movimento.setProdutoId(produtoId);
        movimento.setTipo(TipoMovimento.DEVOLUCAO);
        movimento.setQuantidade(quantidade);
        movimento.setQuantidadeAnterior(quantidadeAnterior);
        movimento.setNovaQuantidade(novaQuantidade);
        movimento.setMotivo(motivo);
        movimento.setReferenciaId(referenciaId);
        movimento.setDataCriacao(LocalDateTime.now());
        return converterParaDTO(movimentoRepository.save(movimento));
    }

    public MovimentoStockResponseDTO registarPerda(String produtoId, Integer quantidade, String motivo) 
    {
        Produto produto = produtoService.procurar(produtoId);
        validarQuantidade(quantidade, "A quantidade é obrigatória.");

        if (quantidade == 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"A quantidade deve ser maior que zero.");
        }

        validarDados(motivo, "O motivo é obrigatório.");

        Integer quantidadeAnterior = produto.getQuantidade();

        validarStockDisponivel(quantidadeAnterior, quantidade);

        Integer novaQuantidade = quantidadeAnterior - quantidade;

        produto.setQuantidade(novaQuantidade);
        produtoRepository.save(produto);

        MovimentoStock movimento = new MovimentoStock();

        movimento.setProdutoId(produtoId);
        movimento.setTipo(TipoMovimento.PERDA);
        movimento.setQuantidade(quantidade);
        movimento.setQuantidadeAnterior(quantidadeAnterior);
        movimento.setNovaQuantidade(novaQuantidade);
        movimento.setMotivo(motivo);
        movimento.setDataCriacao(LocalDateTime.now());
        return converterParaDTO(movimentoRepository.save(movimento));
    }

    // Listagens
    public MovimentoStock procurar(String id) 
    {
        validarDados(id, "O ID do movimento é obrigatório.");
        return movimentoRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Movimento não encontrado."));
    }

    public List<MovimentoStockResponseDTO> listarTodos() 
    {
        return movimentoRepository.findAll().stream().map(this::converterParaDTO).collect(Collectors.toList());
    }

    public MovimentoStockResponseDTO listarPorId(String id) 
    {
        return converterParaDTO(procurar(id));
    }

    public List<MovimentoStockResponseDTO> listarPorTipoMovimento(TipoMovimento tipo) 
    {
        validarTipo(tipo, "O tipo de movimento é obrigatório.");
        return movimentoRepository.findByTipo(tipo).stream().map(this::converterParaDTO).collect(Collectors.toList());
    }

    public List<MovimentoStockResponseDTO> listarPorProduto(String produtoId) 
    {
        validarDados(produtoId, "O ID do produto é obrigatório.");
        return movimentoRepository.findByProdutoId(produtoId).stream().map(this::converterParaDTO).collect(Collectors.toList());
    }

    public List<MovimentoStockResponseDTO> listarPorMotivo(String motivo) 
    {
        validarDados(motivo, "O motivo é obrigatório.");
        return movimentoRepository.findByMotivo(motivo).stream().map(this::converterParaDTO).collect(Collectors.toList());
    }

    public List<MovimentoStockResponseDTO> listarPorPeriodo(LocalDateTime inicio, LocalDateTime fim) 
    {
        if (inicio == null || fim == null || inicio.isAfter(fim)) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"O período indicado é inválido.");
        }
        return movimentoRepository.findByDataCriacaoBetween(inicio, fim).stream().map(this::converterParaDTO).collect(Collectors.toList());
    }

    public MovimentoStockResponseDTO consultarUltimoMovimento(String produtoId) 
    {
        validarDados(produtoId, "O ID do produto é obrigatório.");
        MovimentoStock movimento = movimentoRepository.findFirstByProdutoIdOrderByDataCriacaoDesc(produtoId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Nenhum movimento encontrado para este produto."));
        return converterParaDTO(movimento);
    }

    public List<MovimentoStockResponseDTO> listarRecentes() 
    {
        return movimentoRepository.findTop10ByOrderByDataCriacaoDesc().stream().map(this::converterParaDTO).collect(Collectors.toList());
    }

    public MovimentoStockResponseDTO converterParaDTO(MovimentoStock dados) 
    {
        return new MovimentoStockResponseDTO(
            dados.getId(),
            dados.getProdutoId(),
            dados.getTipo(),
            dados.getMotivo(),
            dados.getReferenciaId(),
            dados.getQuantidade(),
            dados.getQuantidadeAnterior(),
            dados.getNovaQuantidade(),
            dados.getDataCriacao());
    }

    // Funções Auxiliares
    public Integer calcularSaldoAtual(String id) 
    {
        Produto produto = produtoService.procurar(id);
        if (produto.getQuantidade() == null || produto.getQuantidade() < 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Quantidade de stock inválida.");
        }
        return produto.getQuantidade();
    }

    public void verificarMovimentoPorReferencia(String referenciaId) 
    {
        validarDados(referenciaId, "A referência é obrigatória.");
        if (movimentoRepository.findByReferenciaId(referenciaId).isEmpty()) 
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Nenhum movimento encontrado para esta referência.");
        }
    }
}
