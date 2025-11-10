package br.csi.trabalhoimobiliaria.service;



import br.csi.trabalhoimobiliaria.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AutenticacaoService implements UserDetailsService {

    private final UsuarioRepository repository;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {


        UserDetails usuario = repository.findByEmail(email);


        if (usuario == null) {

            throw new UsernameNotFoundException("Usuário ou senha inválidos.");
        }


        return usuario;
    }
}