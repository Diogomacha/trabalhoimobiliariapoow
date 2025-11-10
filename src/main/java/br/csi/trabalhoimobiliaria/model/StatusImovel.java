package br.csi.trabalhoimobiliaria.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Status possível de um imóvel no sistema")
public enum StatusImovel {
    DISPONIVEL,
    ALUGADO,
    VENDIDO
}

