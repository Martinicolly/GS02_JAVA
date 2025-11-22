package br.com.fiap.main;

import br.com.fiap.conexoes.ConexaoFactory;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.sql.Connection;

@Path("/teste")
public class TesteConexao {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Response testarConexao() {
        try {
            ConexaoFactory factory = new ConexaoFactory();
            try (Connection conn = factory.conexao()) {
                if (conn != null && !conn.isClosed()) {
                    return Response.ok("✅ Conexão com Oracle estabelecida com sucesso!").build();
                } else {
                    return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                            .entity("❌ Falha ao conectar com Oracle.")
                            .build();
                }
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro de conexão: " + e.getMessage())
                    .build();
        }
    }
}
