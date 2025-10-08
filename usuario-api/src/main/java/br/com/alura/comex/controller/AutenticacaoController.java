package br.com.alura.comex.controller;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.dto.DadosAutenticacao;
import br.com.alura.comex.dto.DadosTokenJWT;
import br.com.alura.comex.dto.UsuarioAutenticado;
import br.com.alura.comex.infra.security.TokenService;
import br.com.alura.comex.model.Usuario;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {

    private final TokenService tokenService;

    private final AuthenticationManager manager;

    private final RabbitTemplate rabbitTemplate;

    public AutenticacaoController(AuthenticationManager manager, TokenService tokenService,
            RabbitTemplate rabbitTemplate) {
        this.manager = manager;
        this.tokenService = tokenService;
        this.rabbitTemplate = rabbitTemplate;

    }

    @PostMapping
    public ResponseEntity<DadosTokenJWT> efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        var token = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(token);

        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        rabbitTemplate.convertAndSend("fila.usuario",
                new UsuarioAutenticado(dados.login(), tokenJWT, "Ativo", true));

        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }

}
