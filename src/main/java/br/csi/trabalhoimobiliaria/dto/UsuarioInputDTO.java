package br.csi.trabalhoimobiliaria.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioInputDTO(
        @NotBlank(message = "O email é obrigatório")
        @Email(message = "O email fornecido não é válido")
        String email,

        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 6, message = "A senha deve ter no mínimo 6 caracteres")
        String senha,


        String permissao
) {
}
