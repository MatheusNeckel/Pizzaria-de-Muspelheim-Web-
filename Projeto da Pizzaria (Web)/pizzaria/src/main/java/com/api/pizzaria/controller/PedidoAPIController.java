package com.api.pizzaria.controller;

import com.api.pizzaria.model.Pedido;
import com.api.pizzaria.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/pedido")
public class PedidoAPIController {
    
    @Autowired
    PedidoService pedidoService;
    
    @PostMapping("/cadastrar")
    public ResponseEntity<Pedido> addPedido(@RequestBody Pedido pedido) {
        var novoPedido = pedidoService.cadastrarPedido(pedido);

        return new ResponseEntity<>(novoPedido, HttpStatus.CREATED);
    }
    
}
