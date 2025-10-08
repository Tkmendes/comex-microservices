package br.com.alura.comex.consumer.users;

import br.com.alura.comex.dto.UsuarioAutenticado;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AuthUserEvent {
    private String login;

    private String dadosTokenJWT;

    private String status;

    private boolean tipo;

    public AuthUserEvent(UsuarioAutenticado usuario) {
        this.login = usuario.login();
        this.dadosTokenJWT = usuario.dadosTokenJWT();
        this.status = usuario.status();
        this.tipo = usuario.tipo();
    }

    @Override
    public String toString() {
        return "AuthUserEvent [login=" + login + ", dadosTokenJWT=" + dadosTokenJWT + ", status=" + status + ", tipo="
                + tipo + "]";
    }
}
