package br.csi.trabalhoimobiliaria.repository;

import br.csi.trabalhoimobiliaria.model.Proprietario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProprietarioRepository extends JpaRepository<Proprietario, Long> {
    Optional<Proprietario> findByUuid(UUID uuid);
}
