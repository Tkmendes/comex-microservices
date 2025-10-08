package br.com.alura.comex.dto;

public record UsuarioAutenticado(
                String login,
                String dadosTokenJWT,
                String status,
                boolean tipo) {
}
