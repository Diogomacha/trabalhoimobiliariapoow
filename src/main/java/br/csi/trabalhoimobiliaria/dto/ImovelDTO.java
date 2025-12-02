package br.csi.trabalhoimobiliaria.dto;

import br.csi.trabalhoimobiliaria.model.Imovel;
import br.csi.trabalhoimobiliaria.model.StatusImovel;

import java.math.BigDecimal;

public record ImovelDTO(
        Long id,
        String uuid,
        String endereco,
        String tipo,
        BigDecimal valor,
        StatusImovel status,
        ProprietarioDTO proprietario
) {
    public ImovelDTO(Imovel imovel) {
        this(
                imovel.getIdImovel(),
                imovel.getUuid().toString(),
                imovel.getEndereco(),
                imovel.getTipo(),
                imovel.getValor(),
                imovel.getStatus(),
                imovel.getProprietario() != null ? new ProprietarioDTO(imovel.getProprietario()) : null
        );
    }
}
