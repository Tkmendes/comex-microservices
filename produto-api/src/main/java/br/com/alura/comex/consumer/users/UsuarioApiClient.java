package br.com.alura.comex.consumer.users;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import br.com.alura.comex.dto.DadosTokenJWT;

@FeignClient("usuario-api-ms") // O mesmo nome registrado no Eureka
public interface UsuarioApiClient {

    @PostMapping("/token/validate")
    ResponseEntity<Void> validarToken(@RequestBody DadosTokenJWT dados);
}