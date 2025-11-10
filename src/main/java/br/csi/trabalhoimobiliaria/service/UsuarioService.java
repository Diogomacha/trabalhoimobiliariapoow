package br.csi.trabalhoimobiliaria.service;

import br.csi.trabalhoimobiliaria.dto.UsuarioDTO;
import br.csi.trabalhoimobiliaria.dto.UsuarioInputDTO;
import br.csi.trabalhoimobiliaria.model.Usuario;
import br.csi.trabalhoimobiliaria.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;


    public Usuario cadastrar(UsuarioInputDTO dto) {


        Usuario usuario = new Usuario();
        usuario.setEmail(dto.email());


        usuario.setSenha(new BCryptPasswordEncoder().encode(dto.senha()));


        if (dto.permissao() == null || dto.permissao().isBlank()) {
            usuario.setPermissao("USER");
        } else {

            usuario.setPermissao(dto.permissao().toUpperCase());
        }


        return repository.save(usuario);
    }


    public UsuarioDTO findUsuario(Long id) {
        Usuario usuario = repository.getReferenceById(id);
        return new UsuarioDTO(usuario);
    }


    public List<UsuarioDTO> findAllUsuarios() {
        return repository.findAll().stream().map(UsuarioDTO::new).toList();
    }
}