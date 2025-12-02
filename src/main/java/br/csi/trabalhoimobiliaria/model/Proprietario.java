package br.csi.trabalhoimobiliaria.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;
import java.util.List;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "proprietario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Schema(description = "Entidade que representa um proprietário de imóveis")
public class Proprietario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do proprietário", example = "1")
    private Long idProprietario;

    @UuidGenerator
    private UUID uuid;

    @NonNull
    @Schema(description = "Nome completo do proprietário", example = "João da Silva")
    private String nome;

    @NonNull
    @Schema(description = "CPF do proprietário", example = "123.456.789-00")
    private String cpf;

    @Schema(description = "Telefone de contato do proprietário", example = "(55) 99999-9999")
    private String telefone;

    @Schema(description = "E-mail do proprietário", example = "joao@gmail.com")
    private String email;

    @JsonIgnore
    @OneToMany(mappedBy = "proprietario", cascade = CascadeType.ALL)
    private List<Imovel> imoveis;
}

