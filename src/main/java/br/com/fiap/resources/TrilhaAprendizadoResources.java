package br.com.fiap.resources;

import br.com.fiap.beans.TrilhaAprendizado;
import br.com.fiap.bo.TrilhaAprendizadobo;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/trilhas") // endpoint base
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TrilhaAprendizadoResources {

    private final TrilhaAprendizadobo trilhaBo = new TrilhaAprendizadobo();

    @GET
    public List<TrilhaAprendizado> listar() throws Exception {
        return trilhaBo.selecionarBo();
    }

    @POST
    public Response inserir(TrilhaAprendizado trilha) throws Exception {
        trilhaBo.inserirBo(trilha);
        return Response.status(Response.Status.CREATED)
                .entity("Trilha de aprendizado inserida com sucesso!")
                .build();
    }

    @PUT
    public Response atualizar(TrilhaAprendizado trilha) throws Exception {
        trilhaBo.atualizarBo(trilha);
        return Response.ok("Trilha de aprendizado atualizada com sucesso!").build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") int idTrilha) throws Exception {
        trilhaBo.deletarBo(idTrilha);
        return Response.ok("Trilha de aprendizado deletada com sucesso! ID: " + idTrilha).build();
    }
}

