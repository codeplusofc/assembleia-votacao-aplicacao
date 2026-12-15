package com.pauta.aplicacao.controller;

import com.pauta.aplicacao.DTO.UsuarioResponseDTO;
import com.pauta.aplicacao.model.Usuario;
import com.pauta.aplicacao.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public List<UsuarioResponseDTO> listarUsuarios() {
     return usuarioService.listarUsuarios();
    }

    @GetMapping("/{id}")
    public UsuarioResponseDTO buscarPorId(@PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    }

    @PostMapping
    public UsuarioResponseDTO criarUsuario(@RequestBody Usuario usuario) {
        return usuarioService.criarUsuario(usuario);

    }

    @DeleteMapping("/{id}")
    public void deletarUsuarioPorId(@PathVariable Long id) {
        usuarioService.deletarUsuarioPorId(id);
    }
}