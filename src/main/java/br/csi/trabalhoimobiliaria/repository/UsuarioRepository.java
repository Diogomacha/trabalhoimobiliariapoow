package br.csi.trabalhoimobiliaria.repository;

import br.csi.trabalhoimobiliaria.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Método usado pelo Spring Security para carregar o usuário durante o login
    UserDetails findByEmail(String email);

    // MÉTODO ESSENCIAL para o UsuarioService verificar se o email já existe
    boolean existsByEmail(String email);


}