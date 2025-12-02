package br.csi.trabalhoimobiliaria.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProprietarioInputDTO(
        @NotBlank(message = "O nome é obrigatório")
        @Size(min = 3, message = "O nome deve ter no mínimo 3 caracteres")
        String nome,

        @NotBlank(message = "O CPF é obrigatório")

        String cpf,

        String telefone,

        @Email(message = "O email fornecido não é válido")
        String email
) {
}
