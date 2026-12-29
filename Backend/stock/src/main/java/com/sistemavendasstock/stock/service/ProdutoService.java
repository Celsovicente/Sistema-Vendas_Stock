/*------------------------------------
Tema: Gestão de Stock e Vendas
Nome: Celso Segunda Vicente
Numero: 33019
Ficheiro: ProdutoService.java
Data: 22/11/2026
--------------------------------------*/
package com.sistemavendasstock.stock.service;
import com.sistemavendasstock.stock.model.Produto;
import com.sistemavendasstock.stock.dto.ProdutoRequestDTO;
import com.sistemavendasstock.stock.dto.ProdutoResponseDTO;
import com.sistemavendasstock.stock.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProdutoService 
{

    private final ProdutoRepository produtoRepository;
    public ProdutoService(ProdutoRepository produtoRepository) 
    {
        this.produtoRepository = produtoRepository;
    }


    public void validarDados(String dados, String mensagem) 
    {
        if (dados == null || dados.isBlank()) 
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

    public void verificarCodigoExistente(String codigo) 
    {
        if (produtoRepository.existsByCodigo(codigo)) 
        {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Esse código já existe");
        }
    }

    public ProdutoResponseDTO cadastrar(ProdutoRequestDTO dados) 
    {
        validarDados(dados.nome(), "O nome é obrigatório");
        validarDados(dados.codigo(), "O código é obrigatório");
        validarDados(dados.categoria(), "A categoria é obrigatória");
        validarDados(dados.unidade(), "A unidade é obrigatória");
        validarQuantidade(dados.quantidade(),"A quantidade não pode ser negativa");
        validarQuantidade(dados.estoqueMinimo(),"O stock mínimo não pode ser negativo");

        verificarCodigoExistente(dados.codigo());

        Produto produto = new Produto();

        produto.setNome(dados.nome().trim());
        produto.setDescricao(dados.descricao());
        produto.setCodigo(dados.codigo().trim());
        produto.setCategoria(dados.categoria());
        produto.setUnidade(dados.unidade());
        produto.setQuantidade(dados.quantidade());
        produto.setEstoqueMinimo(dados.estoqueMinimo());

        produto.setAtivo(true);
        produto.setDataCriacao(LocalDateTime.now());
        produto.setDataAtualizacao(LocalDateTime.now());

        Produto salvo = produtoRepository.save(produto);
        return converterParaDTO(salvo);
    }

    public List<ProdutoResponseDTO> listarTudo() 
    {
        return produtoRepository.findAll().stream()
        .map(this::converterParaDTO).collect(Collectors.toList());
    }

    public Produto procurar(String id) 
    {
        return produtoRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Produto não encontrado"));
    }

    public ProdutoResponseDTO listarPorId(String id) 
    {
        return converterParaDTO(procurar(id));
    }

    public ProdutoResponseDTO listarPorCodigo(String codigo) 
    {
        validarDados(codigo, "O código é obrigatório");
        Produto produto = produtoRepository.findByCodigo(codigo)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Produto com esse código não encontrado"));
        return converterParaDTO(produto);
    }

    public ProdutoResponseDTO listarPorNome(String nome) 
    {
        validarDados(nome, "O nome é obrigatório");
        Produto produto = produtoRepository.findByNome(nome)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Produto com esse nome não encontrado"));
        return converterParaDTO(produto);
    }

    public List<ProdutoResponseDTO> listarPorCategoria(String categoria) 
    {
        validarDados(categoria, "A categoria é obrigatória");
        return produtoRepository.findByCategoria(categoria).stream()
        .map(this::converterParaDTO).collect(Collectors.toList());
    }
    
    public ProdutoResponseDTO atualizar(String id, ProdutoRequestDTO dados) 
    {
        Produto produto = procurar(id);
        validarDados(dados.nome(), "O nome é obrigatório");
        validarDados(dados.codigo(), "O código é obrigatório");
        validarDados(dados.categoria(), "A categoria é obrigatória");
        validarDados(dados.unidade(), "A unidade é obrigatória");

        validarQuantidade(dados.estoqueMinimo(),"O stock mínimo não pode ser negativo");

        if (!produto.getCodigo().equals(dados.codigo()) && produtoRepository.existsByCodigo(dados.codigo())) 
        {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Já existe um produto com este código");
        }

        produto.setNome(dados.nome().trim());
        produto.setDescricao(dados.descricao());
        produto.setCodigo(dados.codigo().trim());
        produto.setCategoria(dados.categoria());
        produto.setUnidade(dados.unidade());
        produto.setEstoqueMinimo(dados.estoqueMinimo());

        produto.setDataAtualizacao(LocalDateTime.now());
        Produto atualizado = produtoRepository.save(produto);
        return converterParaDTO(atualizado);
    }

    public void eliminarProduto(String id) 
    {
        Produto produto = procurar(id);
        produtoRepository.delete(produto);
    }

    public void produtoAtivo(Produto produto) 
    {
        if (!Boolean.TRUE.equals(produto.getAtivo())) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Este produto encontra-se desactivado");
        }
    }

    public void verificarProdutoEsgotado(Produto produto) 
    {
        if (produto.getQuantidade() == 0) 
        {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,"Este produto está esgotado");
        }
    }

    public void verificarDisponibilidade(String id, Integer quantidade) 
    {
        if (quantidade == null || quantidade <= 0) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"A quantidade deve ser superior a zero");
        }

        Produto produto = procurar(id);

        produtoAtivo(produto);
        verificarProdutoEsgotado(produto);

        if (produto.getQuantidade() < quantidade) 
        {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Stock insuficiente. Quantidade disponível:"
            + produto.getQuantidade());
        }
    }

    public boolean verificarStockBaixo(Produto produto) 
    {
        return produto.getQuantidade() > 0 && produto.getQuantidade() <= produto.getEstoqueMinimo();
    }

    public ProdutoResponseDTO desativar(String id) 
    {
        Produto produto = procurar(id);
        if (Boolean.FALSE.equals(produto.getAtivo())) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Este produto já se encontra desactivado");
        }

        produto.setAtivo(false);
        produto.setDataAtualizacao(LocalDateTime.now());
        Produto atualizado = produtoRepository.save(produto);
        return converterParaDTO(atualizado);
    }

    public ProdutoResponseDTO ativar(String id) 
    {
        Produto produto = procurar(id);
        if (Boolean.TRUE.equals(produto.getAtivo())) 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Este produto já se encontra activado");
        }

        produto.setAtivo(true);
        produto.setDataAtualizacao(LocalDateTime.now());
        Produto atualizado = produtoRepository.save(produto);
        return converterParaDTO(atualizado);
    }

    public List<ProdutoResponseDTO> listarEsgotados() 
    {
        return produtoRepository.findByQuantidade(0).stream()
        .map(this::converterParaDTO).collect(Collectors.toList());
    }

    public List<ProdutoResponseDTO> listarStockBaixo() 
    {
        return produtoRepository.findProdutosComStockBaixo().stream()
        .map(this::converterParaDTO).collect(Collectors.toList());
    }

    private ProdutoResponseDTO converterParaDTO(Produto dados) 
    {
        return new ProdutoResponseDTO(
            dados.getId(),
            dados.getNome(),
            dados.getDescricao(),
            dados.getCodigo(),
            dados.getCategoria(),
            dados.getUnidade(),
            dados.getQuantidade(),
            dados.getEstoqueMinimo(),
            dados.getAtivo(),
            dados.getDataCriacao(),
            dados.getDataAtualizacao());
    }
}
