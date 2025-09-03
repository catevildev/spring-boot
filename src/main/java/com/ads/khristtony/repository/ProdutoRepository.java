package com.ads.khristtony.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ads.khristtony.entity.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
    // Buscar produtos por categoria
    List<Produto> findByCategoria(String categoria);
    
    // Buscar produtos por nome (contendo)
    List<Produto> findByNomeContainingIgnoreCase(String nome);
    
    // Buscar produtos por faixa de preço
    @Query("SELECT p FROM Produto p WHERE p.preco BETWEEN :minPreco AND :maxPreco")
    List<Produto> findByPrecoBetween(@Param("minPreco") Double minPreco, @Param("maxPreco") Double maxPreco);
    
    // Buscar produtos com estoque mínimo
    List<Produto> findByQuantidadeEstoqueGreaterThanEqual(Integer quantidadeMinima);
    
    // Buscar produtos por categoria e preço máximo
    List<Produto> findByCategoriaAndPrecoLessThanEqual(String categoria, Double precoMaximo);
    
    // Buscar produtos ordenados por preço (mais baratos primeiro)
    List<Produto> findAllByOrderByPrecoAsc();
    
    // Buscar produtos ordenados por preço (mais caros primeiro)
    List<Produto> findAllByOrderByPrecoDesc();
    
    // Buscar produtos ordenados por nome
    List<Produto> findAllByOrderByNomeAsc();
    
    // Buscar produtos com estoque baixo (menos de 10 unidades)
    @Query("SELECT p FROM Produto p WHERE p.quantidadeEstoque < 10")
    List<Produto> findProdutosComEstoqueBaixo();
    
    // Contar produtos por categoria
    long countByCategoria(String categoria);
    
    // Verificar se existe produto com nome específico
    boolean existsByNome(String nome);
}

