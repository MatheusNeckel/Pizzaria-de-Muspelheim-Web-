package com.api.pizzaria.service;

import com.api.pizzaria.model.Pedido;
import com.api.pizzaria.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {
    
    @Autowired
    PedidoRepository pedidoRepository;
    
    public Pedido cadastrarPedido(Pedido pedido) {
        pedido.setId(null);
        pedidoRepository.save(pedido);
        
        return pedido;
    }
    
}
