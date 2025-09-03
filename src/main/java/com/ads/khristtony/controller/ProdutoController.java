package com.ads.khristtony.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ads.khristtony.dto.ProdutoDTO;
import com.ads.khristtony.service.ProdutoService;

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "*")
public class ProdutoController {

    // CONTROLADOR - Produto
    
    @Autowired
    private ProdutoService produtoService;
    
    // CREATE - Criar produto
    @PostMapping
    public ResponseEntity<ProdutoDTO> criarProduto(@RequestBody ProdutoDTO produtoDTO) {
        try {
            ProdutoDTO produtoCriado = produtoService.criarProduto(produtoDTO);
            return new ResponseEntity<>(produtoCriado, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    // Teste simples
    @PostMapping("/teste")
    public ResponseEntity<Map<String, Object>> testeProduto(@RequestBody Map<String, Object> dados) {
        try {
            return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "Dados recebidos com sucesso",
                "dados", dados
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "status", "error",
                "message", "Erro: " + e.getMessage()
            ));
        }
    }
    
    // READ - Listar todos os produtos
    @GetMapping
    public ResponseEntity<List<ProdutoDTO>> listarTodosProdutos() {
        try {
            List<ProdutoDTO> produtos = produtoService.listarTodosProdutos();
            return ResponseEntity.ok(produtos);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // READ - Visualizar produto por ID
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoDTO> visualizarProduto(@PathVariable Long id) {
        try {
            ProdutoDTO produto = produtoService.buscarProdutoPorId(id);
            return ResponseEntity.ok(produto);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    // READ - Buscar produtos por categoria
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProdutoDTO>> buscarProdutosPorCategoria(@PathVariable String categoria) {
        try {
            List<ProdutoDTO> produtos = produtoService.buscarProdutosPorCategoria(categoria);
            return ResponseEntity.ok(produtos);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // READ - Buscar produtos por nome
    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<ProdutoDTO>> buscarProdutosPorNome(@PathVariable String nome) {
        try {
            List<ProdutoDTO> produtos = produtoService.buscarProdutosPorNome(nome);
            return ResponseEntity.ok(produtos);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // READ - Buscar produtos por faixa de preço
    @GetMapping("/preco")
    public ResponseEntity<List<ProdutoDTO>> buscarProdutosPorFaixaPreco(
            @RequestParam Double precoMin, 
            @RequestParam Double precoMax) {
        try {
            List<ProdutoDTO> produtos = produtoService.buscarProdutosPorFaixaPreco(precoMin, precoMax);
            return ResponseEntity.ok(produtos);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // READ - Buscar produtos em estoque
    @GetMapping("/estoque")
    public ResponseEntity<List<ProdutoDTO>> buscarProdutosEmEstoque(
            @RequestParam(defaultValue = "0") Integer quantidadeMinima) {
        try {
            List<ProdutoDTO> produtos = produtoService.buscarProdutosEmEstoque(quantidadeMinima);
            return ResponseEntity.ok(produtos);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // UPDATE - Atualizar produto
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoDTO> atualizarProduto(@PathVariable Long id, 
                                                      @RequestBody ProdutoDTO produtoDTO) {
        try {
            ProdutoDTO produtoAtualizado = produtoService.atualizarProduto(id, produtoDTO);
            return ResponseEntity.ok(produtoAtualizado);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("não encontrado")) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    // DELETE - Excluir produto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirProduto(@PathVariable Long id) {
        try {
            produtoService.excluirProduto(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
