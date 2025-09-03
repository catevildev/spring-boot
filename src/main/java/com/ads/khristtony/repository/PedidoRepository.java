package com.ads.khristtony.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ads.khristtony.entity.Pedido;
import com.ads.khristtony.entity.Usuario;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    
    List<Pedido> findByUsuario(Usuario usuario);
    
    List<Pedido> findByStatus(Pedido.StatusPedido status);
    
    List<Pedido> findByDataPedidoBetween(LocalDateTime dataInicio, LocalDateTime dataFim);
    
    List<Pedido> findByUsuarioAndStatus(Usuario usuario, Pedido.StatusPedido status);
}



