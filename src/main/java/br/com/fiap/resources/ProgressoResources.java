package br.com.fiap.resources;

import br.com.fiap.beans.Progresso;
import br.com.fiap.bo.Progressobo;

import br.com.fiap.bo.Progressobo;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/progresso")

public class ProgressoResources {
    private Progressobo bo = new Progressobo();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Progresso> listar() throws Exception {
        return bo.selecionarBo();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void inserir(Progresso p) throws Exception {
        bo.inserirBo(p);
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public void atualizar(Progresso p) throws Exception {
        bo.atualizarBo(p);
    }

    @DELETE
    @Path("/{id}")
    public void deletar(@PathParam("id") int id) throws Exception {
        bo.deletarBo(id);
    }
}
