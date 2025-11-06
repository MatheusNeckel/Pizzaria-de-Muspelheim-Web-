package com.api.pizzaria.controller;

import com.api.pizzaria.model.Usuario;
import com.api.pizzaria.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UsuarioController {

    @GetMapping("/usuario")
    public String usuario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "TelaCadastroUsuarios";
    }
    
    @GetMapping("/login")
    public String login(Model model) {
        return "TelaLogin";
    }
}
