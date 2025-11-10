package br.csi.trabalhoimobiliaria.dto;

import br.csi.trabalhoimobiliaria.model.Cliente;


public record ClienteDTO(Long id, String nome, String cpf, String email) {


    public ClienteDTO(Cliente cliente) {
        this(cliente.getIdCliente(), cliente.getNome(), cliente.getCpf(), cliente.getEmail());
    }
}