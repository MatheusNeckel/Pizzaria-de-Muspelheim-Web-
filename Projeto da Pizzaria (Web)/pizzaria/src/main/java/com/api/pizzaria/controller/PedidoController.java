package com.api.pizzaria.controller;

import com.api.pizzaria.model.Pedido;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PedidoController {

    @GetMapping("/pedido")
    public String pedido(Model model) {
        model.addAttribute("pedido", new Pedido());
        return "TelaCadastroPedido";
    }
    
    @GetMapping("/lista-pedidos")
    public String listaPedido(Model model) {
        return "TelaPedidos";
    }
}
