package br.csi.trabalhoimobiliaria.service;

import br.csi.trabalhoimobiliaria.dto.ProprietarioInputDTO;
import br.csi.trabalhoimobiliaria.model.Proprietario;
import br.csi.trabalhoimobiliaria.repository.ImovelRepository;
import br.csi.trabalhoimobiliaria.repository.ProprietarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ProprietarioService {

    private final ProprietarioRepository repository;
    private final ImovelRepository imovelRepository;

    public List<Proprietario> listar() {
        return repository.findAll();
    }

    public Proprietario getProprietario(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proprietário não encontrado com o ID: " + id));
    }

    public Proprietario getProprietarioUUID(String uuid) {
        return repository.findByUuid(UUID.fromString(uuid))
                .orElseThrow(() -> new IllegalArgumentException("Proprietário não encontrado com o UUID: " + uuid));
    }


    public Proprietario salvar(ProprietarioInputDTO dto) {


        Proprietario proprietario = new Proprietario();
        proprietario.setNome(dto.nome());
        proprietario.setCpf(dto.cpf());
        proprietario.setTelefone(dto.telefone());
        proprietario.setEmail(dto.email());

        return repository.save(proprietario);
    }


    public Proprietario atualizarUUID(String uuid, ProprietarioInputDTO dto) {
        // 1. Busca o proprietário (já lança 404 se não achar)
        Proprietario proprietario = this.getProprietarioUUID(uuid);


        proprietario.setNome(dto.nome());
        proprietario.setCpf(dto.cpf());
        proprietario.setTelefone(dto.telefone());
        proprietario.setEmail(dto.email());


        return repository.save(proprietario);
    }


    public void deletar(Long id) {

        Proprietario proprietario = this.getProprietario(id);





        repository.delete(proprietario);
    }
}