package com.ads.khristtony.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ads.khristtony.dto.PedidoDTO;
import com.ads.khristtony.entity.Pedido;
import com.ads.khristtony.service.PedidoService;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {
    
    // CONTROLADOR - Pedido
    
    @Autowired
    private PedidoService pedidoService;
    
    // CREATE - Criar pedido
    @PostMapping
    public ResponseEntity<PedidoDTO> criarPedido(@RequestBody PedidoDTO pedidoDTO) {
        try {
            PedidoDTO pedidoCriado = pedidoService.criarPedido(pedidoDTO);
            return new ResponseEntity<>(pedidoCriado, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    // READ - Listar todos os pedidos
    @GetMapping
    public ResponseEntity<List<PedidoDTO>> listarTodosPedidos() {
        try {
            List<PedidoDTO> pedidos = pedidoService.listarTodosPedidos();
            return ResponseEntity.ok(pedidos);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // READ - Visualizar pedido por ID
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> visualizarPedido(@PathVariable Long id) {
        try {
            PedidoDTO pedido = pedidoService.buscarPedidoPorId(id);
            return ResponseEntity.ok(pedido);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    // READ - Buscar pedidos por usuário
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<PedidoDTO>> buscarPedidosPorUsuario(@PathVariable Long usuarioId) {
        try {
            List<PedidoDTO> pedidos = pedidoService.buscarPedidosPorUsuario(usuarioId);
            return ResponseEntity.ok(pedidos);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    // READ - Buscar pedidos por status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<PedidoDTO>> buscarPedidosPorStatus(@PathVariable String status) {
        try {
            Pedido.StatusPedido statusEnum = Pedido.StatusPedido.valueOf(status.toUpperCase());
            List<PedidoDTO> pedidos = pedidoService.buscarPedidosPorStatus(statusEnum);
            return ResponseEntity.ok(pedidos);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // UPDATE - Atualizar pedido
    @PutMapping("/{id}")
    public ResponseEntity<PedidoDTO> atualizarPedido(@PathVariable Long id, 
                                                    @RequestBody PedidoDTO pedidoDTO) {
        try {
            PedidoDTO pedidoAtualizado = pedidoService.atualizarPedido(id, pedidoDTO);
            return ResponseEntity.ok(pedidoAtualizado);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("não encontrado")) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    // UPDATE - Atualizar status do pedido
    @PatchMapping("/{id}/status")
    public ResponseEntity<PedidoDTO> atualizarStatusPedido(@PathVariable Long id, 
                                                          @RequestParam String novoStatus) {
        try {
            Pedido.StatusPedido statusEnum = Pedido.StatusPedido.valueOf(novoStatus.toUpperCase());
            PedidoDTO pedidoAtualizado = pedidoService.atualizarStatusPedido(id, statusEnum);
            return ResponseEntity.ok(pedidoAtualizado);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("não encontrado")) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    // DELETE - Excluir pedido
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirPedido(@PathVariable Long id) {
        try {
            pedidoService.excluirPedido(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
