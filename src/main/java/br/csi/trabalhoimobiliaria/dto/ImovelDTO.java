package br.csi.trabalhoimobiliaria.dto;

import br.csi.trabalhoimobiliaria.model.Imovel;
import br.csi.trabalhoimobiliaria.model.StatusImovel;
import java.math.BigDecimal;

public record ImovelDTO(Long id, String endereco, String tipo, BigDecimal valor, StatusImovel status) {
    public ImovelDTO(Imovel imovel) {
        this(imovel.getIdImovel(), imovel.getEndereco(), imovel.getTipo(),
                imovel.getValor(), imovel.getStatus());
    }
}
