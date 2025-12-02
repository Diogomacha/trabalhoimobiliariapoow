package br.csi.trabalhoimobiliaria.dto;

import br.csi.trabalhoimobiliaria.model.Proprietario;

public record ProprietarioDTO(Long id, String nome, String cpf, String telefone, String email) {
    public ProprietarioDTO(Proprietario proprietario) {
        this(proprietario.getIdProprietario(), proprietario.getNome(), proprietario.getCpf(),
                proprietario.getTelefone(), proprietario.getEmail());
    }
}
