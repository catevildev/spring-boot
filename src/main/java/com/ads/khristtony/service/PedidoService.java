package com.ads.khristtony.service;

import com.ads.khristtony.dto.PedidoDTO;
import com.ads.khristtony.entity.Pedido;
import com.ads.khristtony.entity.Produto;
import com.ads.khristtony.entity.Usuario;
import com.ads.khristtony.repository.PedidoRepository;
import com.ads.khristtony.repository.ProdutoRepository;
import com.ads.khristtony.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PedidoService {
    
    @Autowired
    private PedidoRepository pedidoRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private ProdutoRepository produtoRepository;
    
    // CREATE - Criar pedido
    public PedidoDTO criarPedido(PedidoDTO pedidoDTO) {
        // Buscar usuário
        Optional<Usuario> usuario = usuarioRepository.findById(pedidoDTO.getUsuarioId());
        if (usuario.isEmpty()) {
            throw new RuntimeException("Usuário não encontrado com ID: " + pedidoDTO.getUsuarioId());
        }
        
        // Buscar produtos
        List<Produto> produtos = produtoRepository.findAllById(pedidoDTO.getProdutoIds());
        if (produtos.isEmpty()) {
            throw new RuntimeException("Nenhum produto encontrado");
        }
        
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario.get());
        pedido.setProdutos(produtos);
        pedido.setQuantidade(pedidoDTO.getQuantidade());
        pedido.setValorTotal(pedidoDTO.getValorTotal());
        
        Pedido pedidoSalvo = pedidoRepository.save(pedido);
        return converterParaDTO(pedidoSalvo);
    }
    
    // READ - Listar todos os pedidos
    public List<PedidoDTO> listarTodosPedidos() {
        List<Pedido> pedidos = pedidoRepository.findAll();
        return pedidos.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
    
    // READ - Buscar pedido por ID
    public PedidoDTO buscarPedidoPorId(Long id) {
        Optional<Pedido> pedido = pedidoRepository.findById(id);
        if (pedido.isPresent()) {
            return converterParaDTO(pedido.get());
        }
        throw new RuntimeException("Pedido não encontrado com ID: " + id);
    }
    
    // READ - Buscar pedidos por usuário
    public List<PedidoDTO> buscarPedidosPorUsuario(Long usuarioId) {
        Optional<Usuario> usuario = usuarioRepository.findById(usuarioId);
        if (usuario.isPresent()) {
            List<Pedido> pedidos = pedidoRepository.findByUsuario(usuario.get());
            return pedidos.stream()
                    .map(this::converterParaDTO)
                    .collect(Collectors.toList());
        }
        throw new RuntimeException("Usuário não encontrado com ID: " + usuarioId);
    }
    
    // READ - Buscar pedidos por status
    public List<PedidoDTO> buscarPedidosPorStatus(Pedido.StatusPedido status) {
        List<Pedido> pedidos = pedidoRepository.findByStatus(status);
        return pedidos.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
    
    // UPDATE - Atualizar pedido
    public PedidoDTO atualizarPedido(Long id, PedidoDTO pedidoDTO) {
        Optional<Pedido> pedidoExistente = pedidoRepository.findById(id);
        if (pedidoExistente.isPresent()) {
            Pedido pedido = pedidoExistente.get();
            
            // Atualizar status se fornecido
            if (pedidoDTO.getStatus() != null) {
                pedido.setStatus(pedidoDTO.getStatus());
            }
            
            // Atualizar outros campos se fornecidos
            if (pedidoDTO.getQuantidade() != null) {
                pedido.setQuantidade(pedidoDTO.getQuantidade());
            }
            
            if (pedidoDTO.getValorTotal() != null) {
                pedido.setValorTotal(pedidoDTO.getValorTotal());
            }
            
            Pedido pedidoAtualizado = pedidoRepository.save(pedido);
            return converterParaDTO(pedidoAtualizado);
        }
        throw new RuntimeException("Pedido não encontrado com ID: " + id);
    }
    
    // UPDATE - Atualizar status do pedido
    public PedidoDTO atualizarStatusPedido(Long id, Pedido.StatusPedido novoStatus) {
        Optional<Pedido> pedidoExistente = pedidoRepository.findById(id);
        if (pedidoExistente.isPresent()) {
            Pedido pedido = pedidoExistente.get();
            pedido.setStatus(novoStatus);
            
            Pedido pedidoAtualizado = pedidoRepository.save(pedido);
            return converterParaDTO(pedidoAtualizado);
        }
        throw new RuntimeException("Pedido não encontrado com ID: " + id);
    }
    
    // DELETE - Excluir pedido
    public void excluirPedido(Long id) {
        if (pedidoRepository.existsById(id)) {
            pedidoRepository.deleteById(id);
        } else {
            throw new RuntimeException("Pedido não encontrado com ID: " + id);
        }
    }
    
    // Método auxiliar para converter Entity para DTO
    private PedidoDTO converterParaDTO(Pedido pedido) {
        List<Long> produtoIds = pedido.getProdutos().stream()
                .map(Produto::getId)
                .collect(Collectors.toList());
        
        return new PedidoDTO(
            pedido.getId(),
            pedido.getUsuario().getId(),
            produtoIds,
            pedido.getQuantidade(),
            pedido.getValorTotal(),
            pedido.getDataPedido(),
            pedido.getStatus()
        );
    }
}

