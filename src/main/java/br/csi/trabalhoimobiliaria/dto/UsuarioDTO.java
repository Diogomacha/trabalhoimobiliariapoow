package br.csi.trabalhoimobiliaria.dto;

import br.csi.trabalhoimobiliaria.model.Usuario;

public record UsuarioDTO(Long id, String email, String permissao) {
    public UsuarioDTO(Usuario usuario) {
        this(usuario.getId(), usuario.getEmail(), usuario.getPermissao());
    }
}
