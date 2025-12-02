package br.csi.trabalhoimobiliaria.controller;

import br.csi.trabalhoimobiliaria.dto.ProprietarioDTO;
import br.csi.trabalhoimobiliaria.dto.ProprietarioInputDTO;
import br.csi.trabalhoimobiliaria.model.Proprietario;
import br.csi.trabalhoimobiliaria.service.ProprietarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/proprietario")
@Tag(name = "Proprietários", description = "Operações relacionadas aos proprietários de imóveis")
public class ProprietarioController {

    private final ProprietarioService service;

    public ProprietarioController(ProprietarioService service) {
        this.service = service;
    }


    @GetMapping("/listar")
    @Operation(summary = "Listar todos os proprietários")
    public ResponseEntity<List<ProprietarioDTO>> listar() {
        List<ProprietarioDTO> proprietarios = this.service.listar()
                .stream()
                .map(ProprietarioDTO::new)
                .toList();

        return ResponseEntity.ok(proprietarios);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Buscar proprietário por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proprietário encontrado",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProprietarioDTO.class))),
            @ApiResponse(responseCode = "404", description = "Proprietário não encontrado")
    })
    public ResponseEntity<ProprietarioDTO> proprietario(@PathVariable Long id) {
        Proprietario proprietario = this.service.getProprietario(id);
        return ResponseEntity.ok(new ProprietarioDTO(proprietario));
    }


    @GetMapping("/uuid/{uuid}")
    @Operation(summary = "Buscar proprietário por UUID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proprietário encontrado",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProprietarioDTO.class))),
            @ApiResponse(responseCode = "404", description = "Proprietário não encontrado")
    })
    public ResponseEntity<ProprietarioDTO> proprietarioUUID(@PathVariable String uuid) {
        Proprietario proprietario = this.service.getProprietarioUUID(uuid);
        return ResponseEntity.ok(new ProprietarioDTO(proprietario));
    }


    @PostMapping
    @Operation(summary = "Cadastrar um novo proprietário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Proprietário cadastrado com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProprietarioDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "409", description = "CPF ou Email já cadastrado")
    })
    public ResponseEntity<ProprietarioDTO> salvar(
            @Valid @RequestBody ProprietarioInputDTO dto,
            UriComponentsBuilder uriBuilder
    ) {
        Proprietario proprietarioSalvo = this.service.salvar(dto);

        URI uri = uriBuilder
                .path("/api/proprietario/uuid/{uuid}")
                .buildAndExpand(proprietarioSalvo.getUuid())
                .toUri();

        return ResponseEntity.created(uri).body(new ProprietarioDTO(proprietarioSalvo));
    }


    @PutMapping("/uuid/{uuid}")
    @Operation(summary = "Atualizar um proprietário por UUID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proprietário atualizado com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProprietarioDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Proprietário não encontrado"),
            @ApiResponse(responseCode = "409", description = "CPF ou Email já cadastrado")
    })
    public ResponseEntity<ProprietarioDTO> atualizarUUID(
            @PathVariable String uuid,
            @Valid @RequestBody ProprietarioInputDTO dto
    ) {
        Proprietario proprietarioAtualizado = this.service.atualizarUUID(uuid, dto);

        return ResponseEntity.ok(new ProprietarioDTO(proprietarioAtualizado));
    }


    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir um proprietário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Proprietário excluído com sucesso"),
            @ApiResponse(responseCode = "404", description = "Proprietário não encontrado"),
            @ApiResponse(responseCode = "409", description = "Proprietário com imóveis não pode ser excluído")
    })
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        this.service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
