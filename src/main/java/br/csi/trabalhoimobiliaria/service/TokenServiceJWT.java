package br.csi.trabalhoimobiliaria.service;


import br.csi.trabalhoimobiliaria.model.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenServiceJWT {


    @Value("${app.secret.key:palavra-secreta-padrao}")
    private String palavraSecreta;


    public String gerarToken(Usuario usuario) {
        try {

            Algorithm algorithm = Algorithm.HMAC256(this.palavraSecreta);

            return JWT.create()
                    .withIssuer("API Trabalho Imobiliaria")


                    .withSubject(usuario.getEmail())

                    .withExpiresAt(dataExpiracao())
                    .sign(algorithm);
        } catch (JWTCreationException exception){
            throw new RuntimeException("Erro ao gerar token JWT", exception);
        }
    }


    public String getSubject(String tokenJWT) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(this.palavraSecreta);

            return JWT.require(algorithm)
                    .withIssuer("API Trabalho Imobiliaria")
                    .build()
                    .verify(tokenJWT)
                    .getSubject();

        } catch (JWTVerificationException exception){
            throw new RuntimeException("Token JWT inválido ou expirado!");
        }
    }


    private Instant dataExpiracao() {
        return LocalDateTime.now()
                .plusHours(2)
                .toInstant(ZoneOffset.of("-03:00"));
    }
}