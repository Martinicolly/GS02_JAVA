package br.com.fiap.resources;

import br.com.fiap.beans.Usuario;
import br.com.fiap.bo.Usuariobo;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/usuarios") // endpoint base
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResources {

    private final Usuariobo usuarioBo = new Usuariobo();

    @GET
    public List<Usuario> listar() throws Exception {
        return usuarioBo.selecionarBo();
    }

    @POST
    public Response inserir(Usuario usuario) throws Exception {
        usuarioBo.inserirBo(usuario);
        return Response.status(Response.Status.CREATED)
                .entity("Usuário inserido com sucesso!")
                .build();
    }

    @PUT
    public Response atualizar(Usuario usuario) throws Exception {
        usuarioBo.atualizarBo(usuario);
        return Response.ok("Usuário atualizado com sucesso!").build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") int idUsuario) throws Exception {
        usuarioBo.deletarBo(idUsuario);
        return Response.ok("Usuário deletado com sucesso! ID: " + idUsuario).build();
    }
}
