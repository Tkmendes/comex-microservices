package br.com.alura.comex.infra;

import java.sql.SQLException;

import org.h2.tools.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ServerConfiguration {

    @Value("${h2.tcp.port:9093}")
    private String h2TcpPort;

    /**
     * Inicia um servidor H2 TCP para que outras aplicações (microsserviços)
     * possam se conectar ao mesmo banco de dados em memória.
     * A porta é configurável via application.properties (h2.tcp.port).
     */
    @Bean(initMethod = "start", destroyMethod = "stop")
    public Server h2Server() throws SQLException {
        return Server.createTcpServer("-tcp", "-tcpAllowOthers", "-tcpPort", h2TcpPort);
    }
}