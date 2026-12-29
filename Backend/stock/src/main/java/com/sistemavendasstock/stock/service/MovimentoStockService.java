/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: MovimentoStockService.java
Data: 20/12/2026
--------------------------------------*/
package com.sistemavendasstock.stock.service;
import com.sistemavendasstock.stock.model.MovimentoStock;
import com.sistemavendasstock.stock.model.Produto;
import com.sistemavendasstock.stock.service.ProdutoService;
import com.sistemavendasstock.stock.repository.ProdutoRepository;
import com.sistemavendasstock.stock.model.enuns.TipoMovimento;
import com.sistemavendasstock.stock.dto.MovimentoStockRequestDTO;
import com.sistemavendasstock.stock.dto.MovimentoStockResponseDTO;
import com.sistemavendasstock.stock.repository.MovimentoStockRepository;
import org.apache.tomcat.util.http.parser.HttpParser;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class MovimentoStockService
{
    private final ProdutoService produtoService;
    private ProdutoRepository produtoRepository;
    private final MovimentoStockRepository movimentoRespository;

    public MovimentoStockService(MovimentoStockRepository movimentoRepository, ProdutoService produtoService)
    {
        this.movimentoRespository = movimentoRepository;
        this.produtoService = produtoService;
    }

    public void validarDados(String dados, String mensagem)
    {
        if(dados == null || dados.isBlank())
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensagem);
        }
    }

    public void validarTipo(TipoMovimento tipo, String mensagem)
    {
        if(tipo == null)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensagem);
        }
    }

    public MovimentoStockResponseDTO criar(MovimentoStockRequestDTO dados)
    {
       validarDados(dados.produtoId(), "O id do produto não pode ser nulo");
       validarTipo(dados.tipo(), "O tipo de movimento não pode ser nulo");
       validarDados(dados.motivo(), "O motivo não pode ser nulo");
       validarQuantidade(dados.quantidade(), "A quantidade não pode ser negativa");

       Produto produto = produtoService.procurar(dados.produtoId());
       Integer quantidadeAnterior = produto.getQuantidade();
       Integer novaQuantidade;

       switch (dados.tipo()) 
        {
            case ENTRADA, DEVOLUCAO ->
            {
                novaQuantidade = quantidadeAnterior + dados.quantidade();
                break;
            }
            case SAIDA, PERDA ->
            {
                validarStockDisponivel(quantidadeAnterior, dados.quantidade());
                novaQuantidade = quantidadeAnterior - dados.quantidade();
                break;
            }
            case AJUSTE ->
            {
                novaQuantidade = dados.quantidade();
                break;
            }
            default ->
            {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Tipo de movimento inválido");
                break;
            }    
       }
       produto.setQuantidade(novaQuantidade);
       produtoService.atualizar(produto);
       
       MovimentoStock movimento = new MovimentoStock();

       movimento.setProdutoId(dados.produtoId());
       movimento.setTipo(dados.tipo());
       movimento.setMotivo(dados.motivo());
       movimento.setReferenciaId(dados.referenciaId());
       movimento.setQuantidade(dados.quantidade());
       movimento.setQuantidadeAnterior(dados.quantidadeAnterior());
       movimento.setNovaQuantidade(dados.novaQuantidade());
       movimento.setDataCriacao(LocalDateTime.now());

       MovimentoStock salvar = movimentoRespository.save(movimento);
       converterParaDTO(salvar);
    }

    public MovimentoStockResponseDTO atualizar(String id, MovimentoStockRequestDTO dados)
    {
        MovimentoStock movimento = procurar(id);
        
       validarDados(dados.produtoId(), "O id do produto não pode ser nulo");
       validarTipo(dados.tipo(), "O tipo de movimento não pode ser nulo");
       validarDados(dados.motivo(), "O motivo não pode ser nulo");
       validarQuantidade(dados.quantidade(), "A quantidade não pode ser negativa");

       if(movimento.getProdutoId().equals(dados.produtoId()) && movimentoRespository.existexistsByProdutoId(dados.produtoId()))
       {
           throw new ResponseStatusException(HttpStatus.CONFLICT,"Já existe um produto com este código");
       }

       movimento.setProdutoId(dados.produtoId());
       movimento.setTipo(dados.tipo());
       movimento.setMotivo(dados.motivo());
       movimento.setReferenciaId(dados.referenciaId());
       MovimentoStock salvar = movimentoRespository.save(movimento);
       converterParaDTO(salvar);
    }

    public void eliminarMovimento(String id)
    {
        MovimentoStock movimento = procurar(id);
        movimentoRespository.delete(movimento);
    }

    /*----- Principais Operações -----*/
    public MovimentoStockResponseDTO registrarEntrada(String produtoId, Integer quantidade, String motivo)
    {
        Produto produto = produtoRepository.findById(produtoId)
        .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        if(quantidade == null || quantidade <= 0)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A quantidade deve ser maior que zero");
        }

        if(motivo == null || motivo.isBlank())
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O motivo é obrigatório");
        }

        Integer quantidadeAnterior = produto.getQuantidade();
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
        MovimentoStock salvo = movimentoRespository.save(movimento);
        return converterParaDTO(salvo);
    }

    public MovimentoStockResponseDTO registarSaida(String produtoId, Integer quantidade, String motivo)
    {
        Produto produto = produtoRepository.findById(produtoId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "O id deste produto não foi encontrado"));
    
        if(quantidade == null || quantidade <= 0)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O valor da quantidade não pode ser negativo");
        }

        if(motivo == null || motivo.isBlank())
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O motivo não pode ser nulo.");
        }

        Integer quantidadeAtual = produto.getQuantidade();

        if(quantidade > quantidadeAtual)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não temos quantidades suficientes");
        }

        Integer quantidadePedida = quantidade - quantidadeAtual;
        produtoRepository.save(produto);

        MovimentoStock movimento = new MovimentoStock();
        movimento.setProdutoId(produtoId);
        movimento.setTipo(TipoMovimento.SAIDA);
        movimento.setQuantidade(quantidade);
        movimento.setQuantidadeAnterior(quantidadeAtual);
        movimento.setNovaQuantidade(quantidadePedida);
        movimento.setMotivo(motivo);

        MovimentoStock movimentoGuardado = movimentoRespository.save(movimento);
        return converterParaDTO(movimentoGuardado);
    }

    public MovimentoStockResponseDTO registarAjuste(String produtoId, Integer novaQuantidade, String motivo)
    {
        Produto produto = produtoRepository.findById(produtoId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "O id deste produto não foi encontrado"));
    
        if(novaQuantidade == null || novaQuantidade <= 0)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O valor da quantidade não pode ser negativo");
        }

        if(motivo == null || motivo.isBlank())
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O motivo não pode ser nulo.");
        }

        Integer quantidadeAtual = produto.getQuantidade();

        if(quantidade > quantidadeAtual)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não temos quantidades suficientes");
        }

        Integer quantidadePedida = quantidade - quantidadeAtual;
        produtoRepository.save(produto);

        MovimentoStock movimento = new MovimentoStock();
        movimento.setProdutoId(produtoId);
        movimento.setTipo(TipoMovimento.SAIDA);
        movimento.setQuantidade(quantidade);
        movimento.setQuantidadeAnterior(quantidadeAtual);
        movimento.setNovaQuantidade(quantidadePedida);
        movimento.setMotivo(motivo);

        MovimentoStock movimentoGuardado = movimentoRespository.save(movimento);
        return converterParaDTO(movimentoGuardado);
    }

    /* Listagens */
    private MovimentoStock procurar(String id)
    {
        return movimentoRespository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Id não encotrado"));
    }

    public List<MovimentoStockResponseDTO> listarTodos()
    {
        return movimentoRespository.findAll().stream()
        .map(this::converterParaDTO).collect(Collectors.toList());
    }

    public MovimentoStockResponseDTO listarPorId(String id)
    {
        return converterParaDTO(procurar(id));
    }

    public List<MovimentoStockResponseDTO> listarPorTipoMovimento(TipoMovimento tipo)
    {
        validarTipo(tipo, null);
        return movimentoRespository.findByTipoMovimento(tipo).stream().map(this::converterParaDTO).collect(Collectors.toList());
    }

    public List<MovimentoStockResponseDTO> listarPorProduto(String produtoId)
    {
        validarDados(produtoId, "O id do produto não pode ser nulo");
        return movimentoRespository.findByProdutoId(produtoId).stream().map(this::converterParaDTO).collect(Collectors.toList());
    }

    public List<MovimentoStockResponseDTO> listarPorMotivo(String motivo)
    {
        validarDados(motivo, "O motivo não pode ser nulo");
        return movimentoRespository.findByMotivo(motivo).stream().map(this::converterParaDTO).collect(Collectors.toList());
    }

    public List<MovimentoStockResponseDTO> listarPorPeriodo(LocalDateTime inicio, LocalDateTime fim)
    {
        return movimentoRespository.findByPeriodo(inicio, fim).stream().map(this::converterParaDTO)
        .collect(Collectors.toList());
    }

    public MovimentoStockResponseDTO consultarUltimoMovimento(String produtoId)
    {
        MovimentoStock movimento = movimentoRespository.findFirstByProdutoIdOrderByDataCriacaoDesc(produtoId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Nenhum movimento encontrado para este produto."));
        return converterParaDTO(procurar(produtoId));
    }

    public List<MovimentoStockResponseDTO> listarRecentes()
    {

    }

    private MovimentoStockResponseDTO converterParaDTO(MovimentoStock dados)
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

    /* Funções auxiliares  */
    public void validarQuantidade(Integer quantidade, String mensagem)
    {
        if(quantidade == null || quantidade <= 0)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensagem);
        }
    }
    
    public void validarTipoMovimento(TipoMovimento tipo)
    {
        if(tipo == null)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Esse tipo de movimvento não é válido");
        }
    }

    public void saldoAtual()
    {
    }

    public void validarStockDisponivel(Integer stock, Integer quantidade)
    {
        if(stock == null ||  stock < quantidade)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stock insuficiente para realizar esta operação");
        }
    }

    public void verificarMovimentoPorReferencia(String referenciaId)
    {
    }

/* 
1. Operações principais
- registarEntrada()
- registarSaida()
- registarAjuste()
- registarDevolucao()
- registarPerda()

2. Consultas
- listarTodos()
- listarPorId()
- listarPorProduto()
- listarPorTipo()
- listarPorPeriodo()
- listarRecentes()

3. Validações e controlo
- procurar()
- validarQuantidade()
- validarStockDisponivel()
- calcularSaldoAtual()
- verificarMovimentoPorReferencia()

4. Integração
- processarSaidaPorVenda()
- processarDevolucaoPorVenda()
- processarCancelamentoVenda()
*/
}

