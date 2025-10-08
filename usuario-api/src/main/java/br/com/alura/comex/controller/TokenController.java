package br.com.alura.comex.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.dto.DadosTokenJWT;
import br.com.alura.comex.infra.security.TokenService;

@RestController
@RequestMapping("/token")
public class TokenController {

    private final TokenService tokenService;

    public TokenController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping("/validate")
    public ResponseEntity<Void> validarToken(@RequestBody DadosTokenJWT dados) {
        // O método getSubject já lança uma exceção se o token for inválido ou expirado
        tokenService.getSubject(dados.token());
        return ResponseEntity.ok().build();
    }
}