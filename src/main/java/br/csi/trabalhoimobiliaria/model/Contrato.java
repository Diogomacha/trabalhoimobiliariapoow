package br.csi.trabalhoimobiliaria.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "contrato")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Schema(description = "Entidade que representa um contrato de venda ou locação de imóvel")
public class Contrato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do contrato", example = "1")
    private Long idContrato;

    @UuidGenerator
    private UUID uuid;

    @NonNull
    @Schema(description = "Data de início do contrato", example = "2025-01-01")
    private LocalDate dataInicio;

    @Schema(description = "Data de término do contrato", example = "2025-12-31")
    private LocalDate dataFim;

    @NonNull
    @Schema(description = "Tipo de contrato", example = "Locação")
    private String tipoContrato;

    @NonNull
    @Schema(description = "Valor final do contrato", example = "1200.00")
    private BigDecimal valorFinal;

    @ManyToOne
    @JoinColumn(name = "id_imovel", nullable = false)
    private Imovel imovel;

    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @Schema(description = "Indica se o contrato está ativo")
    @Column(nullable = false)
    private boolean ativo = false;
}

