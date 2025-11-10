package br.csi.trabalhoimobiliaria.service;

import br.csi.trabalhoimobiliaria.dto.ImovelInputDTO;
import br.csi.trabalhoimobiliaria.model.Imovel;
import br.csi.trabalhoimobiliaria.model.Proprietario;
import br.csi.trabalhoimobiliaria.model.StatusImovel;
import br.csi.trabalhoimobiliaria.repository.ContratoRepository;
import br.csi.trabalhoimobiliaria.repository.ImovelRepository;
import br.csi.trabalhoimobiliaria.repository.ProprietarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ImovelService {

    private final ImovelRepository repository;
    private final ContratoRepository contratoRepository;
    private final ProprietarioRepository proprietarioRepository;

    public List<Imovel> listar() {
        return repository.findAll();
    }

    public Imovel getImovel(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Imóvel não encontrado com o ID: " + id));
    }

    public Imovel getImovelUUID(String uuid) {
        return repository.findByUuid(UUID.fromString(uuid))
                .orElseThrow(() -> new IllegalArgumentException("Imóvel não encontrado com o UUID: " + uuid));
    }


    public Imovel salvar(ImovelInputDTO dto) {

        Proprietario proprietario = proprietarioRepository.findByUuid(dto.proprietarioUuid())
                .orElseThrow(() -> new IllegalArgumentException("Proprietário não encontrado com o UUID: " + dto.proprietarioUuid()));


        Imovel imovel = new Imovel();
        imovel.setEndereco(dto.endereco());
        imovel.setTipo(dto.tipo());
        imovel.setValor(dto.valor());
        imovel.setProprietario(proprietario);
        imovel.setStatus(StatusImovel.DISPONIVEL);


        return repository.save(imovel);
    }


    public Imovel atualizarUUID(String uuid, ImovelInputDTO dto) {

        Imovel imovel = this.getImovelUUID(uuid);


        Proprietario proprietario = proprietarioRepository.findByUuid(dto.proprietarioUuid())
                .orElseThrow(() -> new IllegalArgumentException("Proprietário não encontrado com o UUID: " + dto.proprietarioUuid()));


        imovel.setEndereco(dto.endereco());
        imovel.setTipo(dto.tipo());
        imovel.setValor(dto.valor());
        imovel.setProprietario(proprietario);



        return repository.save(imovel);
    }


    public void deletar(Long id) {

        Imovel imovel = this.getImovel(id);


        boolean temContratoAtivo = contratoRepository.existsContratoAtivoPorImovel(imovel.getIdImovel());
        if (temContratoAtivo) {

            throw new IllegalStateException("Não é permitido excluir um imóvel com contrato ativo.");
        }


        repository.deleteById(imovel.getIdImovel());
    }


}