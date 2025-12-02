package br.csi.trabalhoimobiliaria.controller;

import br.csi.trabalhoimobiliaria.dto.ImovelDTO;
import br.csi.trabalhoimobiliaria.dto.ImovelInputDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

import br.csi.trabalhoimobiliaria.model.Imovel;
import br.csi.trabalhoimobiliaria.service.ImovelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/imoveis")
@Tag(name = "Imóveis", description = "Operações relacionadas aos imóveis cadastrados")
public class ImovelController {

    private final ImovelService service;

    public ImovelController(ImovelService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar todos os imóveis")
    public ResponseEntity<List<ImovelDTO>> listar() {
        List<ImovelDTO> imoveis = this.service.listar().stream()
                .map(ImovelDTO::new)
                .toList();
        return ResponseEntity.ok(imoveis);
    }

    @Operation(summary = "Buscar imóvel por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Imóvel encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ImovelDTO.class))),
            @ApiResponse(responseCode = "404", description = "Imóvel não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ImovelDTO> imovel(@PathVariable Long id) {
        Imovel imovel = this.service.getImovel(id);
        return ResponseEntity.ok(new ImovelDTO(imovel));
    }

    @GetMapping("/uuid/{uuid}")
    @Operation(summary = "Buscar imóvel por UUID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Imóvel encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ImovelDTO.class))),
            @ApiResponse(responseCode = "404", description = "Imóvel não encontrado")
    })
    public ResponseEntity<ImovelDTO> buscarPorUUID(@PathVariable String uuid) {
        Imovel imovel = this.service.getImovelUUID(uuid);
        return ResponseEntity.ok(new ImovelDTO(imovel));
    }

    @PostMapping
    @Operation(summary = "Cadastrar um novo imóvel")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Imóvel cadastrado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ImovelDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Proprietário não encontrado")
    })
    public ResponseEntity<ImovelDTO> salvar(@Valid @RequestBody ImovelInputDTO dto,
                                            UriComponentsBuilder uriBuilder) {

        Imovel imovelSalvo = this.service.salvar(dto);
        ImovelDTO imovelDTO = new ImovelDTO(imovelSalvo);

        URI uri = uriBuilder.path("/api/imoveis/uuid/{uuid}")
                .buildAndExpand(imovelSalvo.getUuid())
                .toUri();

        return ResponseEntity.created(uri).body(imovelDTO);
    }

    @PutMapping("/uuid/{uuid}")
    @Operation(summary = "Atualizar um imóvel por UUID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Imóvel atualizado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ImovelDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Imóvel ou Proprietário não encontrado")
    })
    public ResponseEntity<ImovelDTO> atualizarUUID(@PathVariable String uuid,
                                                   @Valid @RequestBody ImovelInputDTO dto) {

        Imovel imovelAtualizado = this.service.atualizarUUID(uuid, dto);
        return ResponseEntity.ok(new ImovelDTO(imovelAtualizado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir um imóvel")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Imóvel excluído com sucesso"),
            @ApiResponse(responseCode = "404", description = "Imóvel não encontrado"),
            @ApiResponse(responseCode = "409", description = "Imóvel com contrato ativo não pode ser excluído")
    })
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        this.service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
