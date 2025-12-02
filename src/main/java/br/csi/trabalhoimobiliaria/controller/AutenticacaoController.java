package br.csi.trabalhoimobiliaria.controller;

import br.csi.trabalhoimobiliaria.dto.DadosAutenticacao;
import br.csi.trabalhoimobiliaria.dto.TokenResponseDTO;
import br.csi.trabalhoimobiliaria.dto.UsuarioInputDTO; // NOVO IMPORT
import br.csi.trabalhoimobiliaria.model.Usuario;
import br.csi.trabalhoimobiliaria.service.TokenServiceJWT;
import br.csi.trabalhoimobiliaria.service.UsuarioService; // NOVO IMPORT
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/api/auth")
@AllArgsConstructor
@Tag(name = "Autenticação", description = "Operações de login e registro")
public class AutenticacaoController {

    private final AuthenticationManager manager;
    private final TokenServiceJWT tokenService;
    private final UsuarioService usuarioService;


    @PostMapping("/login")
    @Operation(summary = "Realizar login no sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login bem-sucedido, retorna token JWT"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos (email ou senha em branco)"),
            @ApiResponse(responseCode = "401", description = "Email ou senha incorretos")
    })
    public ResponseEntity<TokenResponseDTO> login(@Valid @RequestBody DadosAutenticacao dados) {
        var autenticacao = new UsernamePasswordAuthenticationToken(dados.email(), dados.senha());
        Authentication autenticado = manager.authenticate(autenticacao);
        Usuario user = (Usuario) autenticado.getPrincipal();
        String token = tokenService.gerarToken(user);

        return ResponseEntity.ok(new TokenResponseDTO(token));
    }



    @PostMapping("/register")
    @Operation(summary = "Registrar novo usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registro bem-sucedido"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou usuário já existe")
    })
    public ResponseEntity<String> register(@Valid @RequestBody UsuarioInputDTO dados) {

        usuarioService.cadastrar(dados);

        return ResponseEntity.ok("Usuário registrado com sucesso.");
    }
}