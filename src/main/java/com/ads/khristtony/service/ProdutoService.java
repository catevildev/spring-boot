package com.ads.khristtony.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ads.khristtony.dto.ProdutoDTO;
import com.ads.khristtony.entity.Produto;
import com.ads.khristtony.repository.ProdutoRepository;

@Service
public class ProdutoService {
    
    @Autowired
    private ProdutoRepository produtoRepository;
    
    // CREATE - Criar produto
    public ProdutoDTO criarProduto(ProdutoDTO produtoDTO) {
        Produto produto = new Produto();
        produto.setNome(produtoDTO.getNome());
        produto.setDescricao(produtoDTO.getDescricao());
        produto.setPreco(produtoDTO.getPreco());
        produto.setQuantidadeEstoque(produtoDTO.getQuantidadeEstoque());
        produto.setCategoria(produtoDTO.getCategoria());
        
        Produto produtoSalvo = produtoRepository.save(produto);
        return converterParaDTO(produtoSalvo);
    }
    
    // READ - Listar todos os produtos
    public List<ProdutoDTO> listarTodosProdutos() {
        List<Produto> produtos = produtoRepository.findAll();
        return produtos.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
    
    // READ - Buscar produto por ID
    public ProdutoDTO buscarProdutoPorId(Long id) {
        Optional<Produto> produto = produtoRepository.findById(id);
        if (produto.isPresent()) {
            return converterParaDTO(produto.get());
        }
        throw new RuntimeException("Produto não encontrado com ID: " + id);
    }
    
    // READ - Buscar produtos por categoria
    public List<ProdutoDTO> buscarProdutosPorCategoria(String categoria) {
        List<Produto> produtos = produtoRepository.findByCategoria(categoria);
        return produtos.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
    
    // READ - Buscar produtos por nome
    public List<ProdutoDTO> buscarProdutosPorNome(String nome) {
        List<Produto> produtos = produtoRepository.findByNomeContainingIgnoreCase(nome);
        return produtos.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
    
    // READ - Buscar produtos por faixa de preço
    public List<ProdutoDTO> buscarProdutosPorFaixaPreco(Double precoMin, Double precoMax) {
        List<Produto> produtos = produtoRepository.findByPrecoBetween(precoMin, precoMax);
        return produtos.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
    
    // READ - Buscar produtos em estoque
    public List<ProdutoDTO> buscarProdutosEmEstoque(Integer quantidadeMinima) {
        List<Produto> produtos = produtoRepository.findByQuantidadeEstoqueGreaterThanEqual(quantidadeMinima);
        return produtos.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
    
    // UPDATE - Atualizar produto
    public ProdutoDTO atualizarProduto(Long id, ProdutoDTO produtoDTO) {
        Optional<Produto> produtoExistente = produtoRepository.findById(id);
        if (produtoExistente.isPresent()) {
            Produto produto = produtoExistente.get();
            
            produto.setNome(produtoDTO.getNome());
            produto.setDescricao(produtoDTO.getDescricao());
            produto.setPreco(produtoDTO.getPreco());
            produto.setQuantidadeEstoque(produtoDTO.getQuantidadeEstoque());
            produto.setCategoria(produtoDTO.getCategoria());
            
            Produto produtoAtualizado = produtoRepository.save(produto);
            return converterParaDTO(produtoAtualizado);
        }
        throw new RuntimeException("Produto não encontrado com ID: " + id);
    }
    
    // DELETE - Excluir produto
    public void excluirProduto(Long id) {
        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
        } else {
            throw new RuntimeException("Produto não encontrado com ID: " + id);
        }
    }
    
    // Método auxiliar para converter Entity para DTO
    private ProdutoDTO converterParaDTO(Produto produto) {
        return new ProdutoDTO(
            produto.getId(),
            produto.getNome(),
            produto.getDescricao(),
            produto.getPreco(),
            produto.getQuantidadeEstoque(),
            produto.getCategoria()
        );
    }
}

