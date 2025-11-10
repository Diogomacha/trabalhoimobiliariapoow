package br.csi.trabalhoimobiliaria.dto;

import jakarta.validation.constraints.DecimalMin; // Importe este
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;  // Importe este
import java.math.BigDecimal;
import java.util.UUID;

public record ImovelInputDTO(
        @NotBlank(message = "O endereço é obrigatório")
        String endereco,

        @NotBlank(message = "O tipo do imóvel é obrigatório")
        String tipo,

        @NotNull(message = "O valor é obrigatório")
        @DecimalMin(value = "0.0", inclusive = false, message = "O valor do imóvel deve ser positivo")

        BigDecimal valor,

        @NotNull(message = "O UUID do proprietário é obrigatório")
        UUID proprietarioUuid
) {
}
