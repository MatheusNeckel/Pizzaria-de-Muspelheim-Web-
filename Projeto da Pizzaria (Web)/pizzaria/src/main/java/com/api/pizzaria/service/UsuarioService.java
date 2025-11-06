package com.api.pizzaria.service;

import com.api.pizzaria.model.Usuario;
import com.api.pizzaria.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    
    @Autowired
    UsuarioRepository usuarioRepository;
    
    public Usuario cadastrarUsuario(Usuario usuario) {
        usuario.setId(null);
        usuarioRepository.save(usuario);
        
        return usuario;
    }
    
}
