package br.com.fiap.resources;

import br.com.fiap.beans.Conquista;
import br.com.fiap.bo.Conquistabo;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.util.*;
@Path("/conquistas")

public class ConquistaResources {
    private Conquistabo conquistabo = new Conquistabo();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Conquista> selecionar() throws Exception {
        return conquistabo.selecionarBo();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserir(Conquista conquista, @Context UriInfo uriInfo) throws Exception {
        conquistabo.inserirBo(conquista);

        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(String.valueOf(conquista.getIdConquista()));

        return Response.created(builder.build()).build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizar(Conquista conquista) throws Exception {
        conquistabo.atualizarBo(conquista);
        return Response.ok().build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") int id) throws Exception {
        conquistabo.deletarBo(id);
        return Response.ok().build();
    }
}

