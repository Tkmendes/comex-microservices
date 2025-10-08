package br.com.alura.comex.consumer.users;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.alura.comex.dto.UsuarioAutenticado;

@Component
public class UserActionsListener {

    @RabbitListener(queues = "fila.usuario")
    public void ouvirFilaUsuario(Message messageUsuario) throws Exception {

        // Lógica para processar a mensagem
        UsuarioAutenticado usuario = new ObjectMapper().readValue(messageUsuario.getBody(), UsuarioAutenticado.class);
        AuthUserEvent authUserEvent = new AuthUserEvent(usuario);
        System.out.println("Usuário autenticado recebido: " + authUserEvent);
    }

}
