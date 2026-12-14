package com.pauta.aplicacao.DTO;

import com.pauta.aplicacao.model.Usuario;

public class UsuarioResponseDTO {
    private long id;
    private String nome;

    public UsuarioResponseDTO(Usuario usuario){
        this.id = usuario.getId();
        this.nome = usuario.getNome();
    }

    public long getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

}
