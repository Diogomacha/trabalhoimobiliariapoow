package br.csi.trabalhoimobiliaria.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record ContratoInputDTO(
        @NotNull(message = "A data de início é obrigatória")
        @FutureOrPresent(message = "A data de início não pode ser no passado")
        LocalDate dataInicio,

        LocalDate dataFim,

        @NotBlank(message = "O tipo do contrato é obrigatório (ex: ALUGUEL, VENDA)")
        String tipoContrato,


        @DecimalMin(value = "0.0", inclusive = false, message = "O valor final, se informado, deve ser positivo")
        BigDecimal valorFinal,

        @NotNull(message = "O UUID do imóvel é obrigatório")
        UUID imovelUuid,

        @NotNull(message = "O UUID do cliente é obrigatório")
        UUID clienteUuid
) {
}
