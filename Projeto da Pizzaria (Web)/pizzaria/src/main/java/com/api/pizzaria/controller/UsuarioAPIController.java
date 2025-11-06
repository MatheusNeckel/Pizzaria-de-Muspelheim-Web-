package com.api.pizzaria.controller;

import com.api.pizzaria.model.Usuario;
import com.api.pizzaria.service.UsuarioService;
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
@RequestMapping("/usuario")
public class UsuarioAPIController {
    
    @Autowired
    UsuarioService usuarioService;
    
    @PostMapping("/cadastrar")
    public ResponseEntity<Usuario> addUsuario(@RequestBody Usuario usuario) {
        var novoUsuario = usuarioService.cadastrarUsuario(usuario);

        return new ResponseEntity<>(novoUsuario, HttpStatus.CREATED);
    }
    
}
