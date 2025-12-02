package br.csi.trabalhoimobiliaria.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public record DadosAutenticacao(
        @NotBlank(message = "O email é obrigatório")
        @Email(message = "Formato de email inválido")
        String email,

        @NotBlank(message = "A senha é obrigatória")
        String senha
) {
}
