
package br.csi.trabalhoimobiliaria.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "cliente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Schema(description = "Entidade que representa um cliente interessado em imóveis")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do cliente", example = "1")
    private Long idCliente;

    @UuidGenerator
    private UUID uuid;

    @NonNull
    @Schema(description = "Nome completo do cliente", example = "Maria Oliveira")
    private String nome;

    @NonNull
    @Schema(description = "CPF do cliente", example = "987.654.321-00")
    private String cpf;

    @Schema(description = "Telefone de contato do cliente", example = "(55) 98888-8888")
    private String telefone;

    @Schema(description = "E-mail do cliente", example = "maria@gmail.com")
    private String email;



    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "cliente_imovel",
            joinColumns = @JoinColumn(name = "id_cliente"),
            inverseJoinColumns = @JoinColumn(name = "id_imovel")
    )
    private List<Imovel> imoveisDeInteresse;
}
