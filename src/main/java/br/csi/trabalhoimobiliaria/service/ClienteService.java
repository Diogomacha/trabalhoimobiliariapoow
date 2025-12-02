package br.csi.trabalhoimobiliaria.service;

import br.csi.trabalhoimobiliaria.dto.ClienteInputDTO;
import br.csi.trabalhoimobiliaria.model.Cliente;
import br.csi.trabalhoimobiliaria.repository.ClienteRepository;
import br.csi.trabalhoimobiliaria.repository.ContratoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;
    private final ContratoRepository contratoRepository;

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public Cliente getCliente(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado com o ID: " + id));
    }

    public Cliente getClienteUUID(String uuid) {
        return repository.findByUuid(UUID.fromString(uuid))
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado com o UUID: " + uuid));
    }


    public Cliente salvar(ClienteInputDTO dto) {

        Cliente cliente = new Cliente();
        cliente.setNome(dto.nome());
        cliente.setCpf(dto.cpf());
        cliente.setTelefone(dto.telefone());
        cliente.setEmail(dto.email());



        return repository.save(cliente);
    }


    public Cliente atualizar(Long id, ClienteInputDTO dto) {

        Cliente cliente = this.getCliente(id);


        cliente.setNome(dto.nome());
        cliente.setCpf(dto.cpf());
        cliente.setTelefone(dto.telefone());
        cliente.setEmail(dto.email());


        return repository.save(cliente);
    }


    public Cliente atualizarUUID(String uuid, ClienteInputDTO dto) {

        Cliente cliente = this.getClienteUUID(uuid);


        cliente.setNome(dto.nome());
        cliente.setCpf(dto.cpf());
        cliente.setTelefone(dto.telefone());
        cliente.setEmail(dto.email());


        return repository.save(cliente);
    }


    public void deletar(Long id) {

        Cliente cliente = getCliente(id);


        contratoRepository.inativarContratosPorCliente(cliente.getIdCliente());


        repository.delete(cliente);
    }
}