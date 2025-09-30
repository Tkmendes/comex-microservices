package br.com.alura.comex.infra;

import java.sql.SQLException;

import org.h2.tools.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ServerConfiguration {

    /**
     * Inicia um servidor H2 TCP para que outras aplicações (microsserviços)
     * possam se conectar ao mesmo banco de dados em memória.
     * O servidor estará disponível na porta 9092.
     */
    @Bean(initMethod = "start", destroyMethod = "stop")
    public Server h2Server() throws SQLException {
        return Server.createTcpServer("-tcp", "-tcpAllowOthers", "-tcpPort", "9092");
    }
}