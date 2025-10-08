package br.com.alura.comex.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import br.com.alura.comex.consumer.users.UsuarioApiClient;
import br.com.alura.comex.dto.DadosTokenJWT;
import feign.FeignException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    private final UsuarioApiClient usuarioApiClient;

    public SecurityFilter(UsuarioApiClient usuarioApiClient) {
        this.usuarioApiClient = usuarioApiClient;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        var tokenJWT = recuperarToken(request);

        if (tokenJWT != null) {
            try {
                // Chama o usuario-api para validar o token
                usuarioApiClient.validarToken(new DadosTokenJWT(tokenJWT));

                // Se a chamada for bem-sucedida (não lançar exceção), consideramos o usuário
                // autenticado.
                // Para simplificar, criamos uma autenticação "genérica".
                var authentication = new UsernamePasswordAuthenticationToken("usuario-validado", null, null);
                SecurityContextHolder.getContext().setAuthentication(authentication);

            } catch (FeignException e) {
                // Se o Feign lançar uma exceção (ex: 4xx, 5xx), o token é inválido.
                // Não fazemos nada, e o Spring Security barrará o acesso.
            }
        }

        filterChain.doFilter(request, response);
    }

    private String recuperarToken(HttpServletRequest request) {
        var authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader != null) {
            return authorizationHeader.replace("Bearer ", "");
        }
        return null;
    }
}