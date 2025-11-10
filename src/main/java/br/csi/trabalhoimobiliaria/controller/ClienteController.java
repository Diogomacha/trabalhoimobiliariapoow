package br.csi.trabalhoimobiliaria.controller;


import br.csi.trabalhoimobiliaria.dto.ClienteDTO;
import br.csi.trabalhoimobiliaria.dto.ClienteInputDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;


import br.csi.trabalhoimobiliaria.model.Cliente;
import br.csi.trabalhoimobiliaria.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
@Tag(name = "Clientes", description = "Operações relacionadas a clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }


    @GetMapping("/listar")
    @Operation(summary = "Listar todos os clientes")
    @ApiResponse(responseCode = "200", description = "Lista de clientes recuperada",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDTO.class)))
    public ResponseEntity<List<ClienteDTO>> listar() {

        List<ClienteDTO> clientes = this.service.listar().stream()
                .map(ClienteDTO::new)
                .toList();
        return ResponseEntity.ok(clientes);
    }


    @Operation(summary = "Buscar cliente por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDTO.class))),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> cliente(@PathVariable Long id) {
        Cliente cliente = this.service.getCliente(id);

        return ResponseEntity.ok(new ClienteDTO(cliente));
    }


    @Operation(summary = "Buscar cliente por UUID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDTO.class))),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<ClienteDTO> cliente(@PathVariable String uuid) {
        Cliente cliente = this.service.getClienteUUID(uuid);
        return ResponseEntity.ok(new ClienteDTO(cliente));
    }


    @PostMapping
    @Operation(summary = "Cadastrar um novo cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cliente cadastrado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "409", description = "CPF ou Email já cadastrado")
    })
    public ResponseEntity<ClienteDTO> salvar(@Valid @RequestBody ClienteInputDTO dto, UriComponentsBuilder uriBuilder) {



        Cliente clienteSalvo = this.service.salvar(dto);


        ClienteDTO clienteDTO = new ClienteDTO(clienteSalvo);


        URI uri = uriBuilder.path("/cliente/uuid/{uuid}").buildAndExpand(clienteSalvo.getUuid()).toUri();


        return ResponseEntity.created(uri).body(clienteDTO);
    }


    @PutMapping("/uuid/{uuid}")
    @Operation(summary = "Atualizar um cliente por UUID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente atualizado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClienteDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado"),
            @ApiResponse(responseCode = "409", description = "CPF ou Email já cadastrado")
    })
    public ResponseEntity<ClienteDTO> atualizarUUID(@PathVariable String uuid, @Valid @RequestBody ClienteInputDTO dto) {


        Cliente clienteAtualizado = this.service.atualizarUUID(uuid, dto);


        return ResponseEntity.ok(new ClienteDTO(clienteAtualizado));
    }


    @DeleteMapping("/{id}")
    @Operation(summary = "Inativar um cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cliente inativado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        this.service.deletar(id);

        return ResponseEntity.noContent().build();
    }


}