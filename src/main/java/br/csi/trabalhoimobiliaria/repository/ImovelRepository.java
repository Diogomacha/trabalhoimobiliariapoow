package br.csi.trabalhoimobiliaria.repository;

import br.csi.trabalhoimobiliaria.model.Imovel;
import br.csi.trabalhoimobiliaria.model.StatusImovel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ImovelRepository extends JpaRepository<Imovel, Long> {

    List<Imovel> findByStatus(StatusImovel status);

    Optional<Imovel> findByUuid(UUID uuid);
}
