package br.csi.trabalhoimobiliaria.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "imovel")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Schema(description = "Entidade que representa um imóvel no sistema")
public class Imovel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do imóvel", example = "1")
    private Long idImovel;

    @UuidGenerator
    private UUID uuid;

    @NonNull
    @Schema(description = "Endereço completo do imóvel", example = "Rua das Flores, 123 - Santa Maria/RS")
    private String endereco;

    @NonNull
    @Schema(description = "Tipo do imóvel", example = "Apartamento")
    private String tipo;

    @NonNull
    @Schema(description = "Valor do imóvel", example = "350000.00")
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Schema(description = "Status do imóvel", example = "DISPONIVEL")
    private StatusImovel status = StatusImovel.DISPONIVEL;

    @ManyToOne
    @JoinColumn(name = "id_proprietario")
    private Proprietario proprietario;

    @JsonIgnore
    @ManyToMany(mappedBy = "imoveisDeInteresse")
    private List<Cliente> clientesInteressados;

    @JsonIgnore
    @OneToMany(mappedBy = "imovel", cascade = CascadeType.ALL)
    private List<Contrato> contratos;
}

