package br.csi.trabalhoimobiliaria.repository;

import br.csi.trabalhoimobiliaria.model.Contrato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Long> {

    @Query(value = "SELECT EXISTS (SELECT 1 FROM contrato WHERE id_imovel = :idImovel AND ativo = true)", nativeQuery = true)
    boolean existsContratoAtivoPorImovel(Long idImovel);

    @Modifying
    @Transactional
    @Query(value = "UPDATE contrato SET ativo = false WHERE id_cliente = :idCliente AND ativo = true", nativeQuery = true)
    void inativarContratosPorCliente(Long idCliente);

    Optional<Contrato> findByUuid(UUID uuid);
}
