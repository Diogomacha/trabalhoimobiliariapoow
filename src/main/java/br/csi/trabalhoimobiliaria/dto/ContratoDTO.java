package br.csi.trabalhoimobiliaria.dto;

import br.csi.trabalhoimobiliaria.model.Contrato;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratoDTO(Long id, LocalDate dataInicio, LocalDate dataFim, String tipoContrato, BigDecimal valorFinal) {
    public ContratoDTO(Contrato contrato) {
        this(contrato.getIdContrato(), contrato.getDataInicio(), contrato.getDataFim(),
                contrato.getTipoContrato(), contrato.getValorFinal());
    }
}

