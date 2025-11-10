package br.csi.trabalhoimobiliaria.controller;


import br.csi.trabalhoimobiliaria.dto.ContratoDTO;
import br.csi.trabalhoimobiliaria.dto.ContratoInputDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;


import br.csi.trabalhoimobiliaria.model.Contrato;
import br.csi.trabalhoimobiliaria.service.ContratoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contrato")
@Tag(name = "Contratos", description = "Operações relacionadas aos contratos de imóveis")
public class ContratoController {

    private final ContratoService service;

    public ContratoController(ContratoService service) {
        this.service = service;
    }


    @GetMapping("/listar")
    @Operation(summary = "Listar todos os contratos")
    public ResponseEntity<List<ContratoDTO>> listar() {
        List<ContratoDTO> contratos = this.service.listar().stream()
                .map(ContratoDTO::new)
                .toList();
        return ResponseEntity.ok(contratos);
    }

    @Operation(summary = "Buscar contrato por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrato encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ContratoDTO.class))),
            @ApiResponse(responseCode = "404", description = "Contrato não encontrado (tratado pelo Handler)")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ContratoDTO> contrato(@PathVariable Long id) {
        Contrato contrato = this.service.getContrato(id);
        return ResponseEntity.ok(new ContratoDTO(contrato));
    }


    @GetMapping("/uuid/{uuid}")
    @Operation(summary = "Buscar contrato por UUID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrato encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ContratoDTO.class))),
            @ApiResponse(responseCode = "404", description = "Contrato não encontrado (tratado pelo Handler)")
    })
    public ResponseEntity<ContratoDTO> contrato(@PathVariable String uuid) {
        Contrato contrato = this.service.getContratoUUID(uuid);
        return ResponseEntity.ok(new ContratoDTO(contrato));
    }


    @PostMapping
    @Operation(summary = "Registrar um novo contrato")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Contrato registrado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ContratoDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos (tratado pelo Handler)"),
            @ApiResponse(responseCode = "404", description = "Cliente ou Imóvel não encontrado (tratado pelo Handler)"),
            @ApiResponse(responseCode = "409", description = "Imóvel já possui um contrato ativo (tratado pelo Handler)")
    })
    public ResponseEntity<ContratoDTO> salvar(@Valid @RequestBody ContratoInputDTO dto, UriComponentsBuilder uriBuilder) {


        Contrato contratoSalvo = this.service.salvar(dto);

        ContratoDTO contratoDTO = new ContratoDTO(contratoSalvo);


        URI uri = uriBuilder.path("/contrato/uuid/{uuid}").buildAndExpand(contratoSalvo.getUuid()).toUri();


        return ResponseEntity.created(uri).body(contratoDTO);
    }


    @PutMapping("/uuid/{uuid}")
    @Operation(summary = "Atualizar um contrato por UUID (ex: data de fim, valor)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrato atualizado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ContratoDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos (tratado pelo Handler)"),
            @ApiResponse(responseCode = "404", description = "Contrato, Cliente ou Imóvel não encontrado (tratado pelo Handler)")
    })
    public ResponseEntity<ContratoDTO> atualizarUUID(@PathVariable String uuid, @Valid @RequestBody ContratoInputDTO dto) {


        Contrato contratoAtualizado = this.service.atualizarUUID(uuid, dto);


        return ResponseEntity.ok(new ContratoDTO(contratoAtualizado));
    }


    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir um contrato")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Contrato excluído com sucesso"),
            @ApiResponse(responseCode = "404", description = "Contrato não encontrado ")
    })
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        this.service.deletar(id);

        return ResponseEntity.noContent().build();
    }
}