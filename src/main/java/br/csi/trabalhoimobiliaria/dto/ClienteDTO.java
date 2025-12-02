package br.csi.trabalhoimobiliaria.dto;

import br.csi.trabalhoimobiliaria.model.Cliente;


public record ClienteDTO(
        Long id,
        String uuid,
        String nome,
        String cpf,
        String email,
        String telefone
) {


    public ClienteDTO(Cliente cliente) {
        this(
                cliente.getIdCliente(),
                cliente.getUuid().toString(),
                cliente.getNome(),
                cliente.getCpf(),
                cliente.getEmail(),
                cliente.getTelefone()
        );
    }
}