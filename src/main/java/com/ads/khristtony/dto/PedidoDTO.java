package com.ads.khristtony.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.ads.khristtony.entity.Pedido;

public class PedidoDTO {
    
    private Long id;
    private Long usuarioId;
    private List<Long> produtoIds;
    private Integer quantidade;
    private Double valorTotal;
    private LocalDateTime dataPedido;
    private Pedido.StatusPedido status;
    
    // Construtores
    public PedidoDTO() {}
    
    public PedidoDTO(Long id, Long usuarioId, List<Long> produtoIds, Integer quantidade, 
                     Double valorTotal, LocalDateTime dataPedido, Pedido.StatusPedido status) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.produtoIds = produtoIds;
        this.quantidade = quantidade;
        this.valorTotal = valorTotal;
        this.dataPedido = dataPedido;
        this.status = status;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getUsuarioId() {
        return usuarioId;
    }
    
    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
    
    public List<Long> getProdutoIds() {
        return produtoIds;
    }
    
    public void setProdutoIds(List<Long> produtoIds) {
        this.produtoIds = produtoIds;
    }
    
    public Integer getQuantidade() {
        return quantidade;
    }
    
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
    
    public Double getValorTotal() {
        return valorTotal;
    }
    
    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }
    
    public LocalDateTime getDataPedido() {
        return dataPedido;
    }
    
    public void setDataPedido(LocalDateTime dataPedido) {
        this.dataPedido = dataPedido;
    }
    
    public Pedido.StatusPedido getStatus() {
        return status;
    }
    
    public void setStatus(Pedido.StatusPedido status) {
        this.status = status;
    }
}
