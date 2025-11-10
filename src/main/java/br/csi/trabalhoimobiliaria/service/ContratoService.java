package br.csi.trabalhoimobiliaria.service;

import br.csi.trabalhoimobiliaria.dto.ContratoInputDTO;
import br.csi.trabalhoimobiliaria.model.Cliente;
import br.csi.trabalhoimobiliaria.model.Contrato;
import br.csi.trabalhoimobiliaria.model.Imovel;
import br.csi.trabalhoimobiliaria.model.StatusImovel;
import br.csi.trabalhoimobiliaria.repository.ClienteRepository;
import br.csi.trabalhoimobiliaria.repository.ContratoRepository;
import br.csi.trabalhoimobiliaria.repository.ImovelRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ContratoService {

    private final ContratoRepository repository;
    private final ImovelRepository imovelRepository;
    private final ClienteRepository clienteRepository;

    public List<Contrato> listar() {
        return repository.findAll();
    }

    public Contrato getContrato(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contrato não encontrado com o ID: " + id));
    }

    public Contrato getContratoUUID(String uuid) {
        return repository.findByUuid(UUID.fromString(uuid))
                .orElseThrow(() -> new IllegalArgumentException("Contrato não encontrado com o UUID: " + uuid));
    }


    @Transactional
    public Contrato salvar(ContratoInputDTO dto) {

        Cliente cliente = clienteRepository.findByUuid(dto.clienteUuid())
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado com o UUID: " + dto.clienteUuid()));

        Imovel imovel = imovelRepository.findByUuid(dto.imovelUuid())
                .orElseThrow(() -> new IllegalArgumentException("Imóvel não encontrado com o UUID: " + dto.imovelUuid()));


        boolean existeContratoAtivo = repository.existsContratoAtivoPorImovel(imovel.getIdImovel());
        if (existeContratoAtivo) {

            throw new IllegalStateException("O imóvel já possui um contrato ativo.");
        }


        BigDecimal valorDoContrato = dto.valorFinal();
        if (valorDoContrato == null || valorDoContrato.compareTo(BigDecimal.ZERO) <= 0) {
            valorDoContrato = imovel.getValor();
        }


        if ("ALUGUEL".equalsIgnoreCase(dto.tipoContrato())) {
            imovel.setStatus(StatusImovel.ALUGADO);
        } else if ("VENDA".equalsIgnoreCase(dto.tipoContrato())) {
            imovel.setStatus(StatusImovel.VENDIDO);
        }
        imovelRepository.save(imovel);


        Contrato contrato = new Contrato();
        contrato.setDataInicio(dto.dataInicio());
        contrato.setDataFim(dto.dataFim());
        contrato.setTipoContrato(dto.tipoContrato());
        contrato.setValorFinal(valorDoContrato);
        contrato.setImovel(imovel);
        contrato.setCliente(cliente);
        contrato.setAtivo(true);

        // 6. Salva e retorna o contrato
        return repository.save(contrato);
    }


    public Contrato atualizarUUID(String uuid, ContratoInputDTO dto) {

        Contrato contrato = this.getContratoUUID(uuid);


        contrato.setDataFim(dto.dataFim());


        if (dto.valorFinal() != null && dto.valorFinal().compareTo(BigDecimal.ZERO) > 0) {
            contrato.setValorFinal(dto.valorFinal());
        }

        return repository.save(contrato);
    }


    public void deletar(Long id) {

        Contrato contrato = this.getContrato(id);


        Imovel imovel = contrato.getImovel();
        if(imovel.getStatus() == StatusImovel.ALUGADO || imovel.getStatus() == StatusImovel.VENDIDO) {

            if(!repository.existsContratoAtivoPorImovel(imovel.getIdImovel())) {
                imovel.setStatus(StatusImovel.DISPONIVEL);
                imovelRepository.save(imovel);
            }
        }

        repository.delete(contrato);
    }
}