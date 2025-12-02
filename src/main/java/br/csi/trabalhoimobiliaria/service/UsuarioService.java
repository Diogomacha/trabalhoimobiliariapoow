package br.csi.trabalhoimobiliaria.service;

import br.csi.trabalhoimobiliaria.dto.UsuarioDTO;
import br.csi.trabalhoimobiliaria.dto.UsuarioInputDTO;
import br.csi.trabalhoimobiliaria.model.Usuario;
import br.csi.trabalhoimobiliaria.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.UUID; // IMPORT ESSENCIAL para gerar o UUID

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;


    public Usuario cadastrar(UsuarioInputDTO dto) {

        // 1. TRATAMENTO DO CONFLITO: Verifica se o email já existe no banco de dados
        // Se já existe, retorna 400 Bad Request
        // (Requer 'boolean existsByEmail(String email);' no UsuarioRepository)
        if (repository.existsByEmail(dto.email())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email já cadastrado.");
        }


        Usuario usuario = new Usuario();
        usuario.setEmail(dto.email());

        // 2. CORREÇÃO DO ERRO 'UUID' NULO (O problema do 409/500 no log)
        // Gera um UUID aleatório para preencher a coluna obrigatória
        usuario.setUuid(UUID.randomUUID());


        // Criptografa a senha antes de salvar
        usuario.setSenha(new BCryptPasswordEncoder().encode(dto.senha()));


        // Define a permissão padrão se não for fornecida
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