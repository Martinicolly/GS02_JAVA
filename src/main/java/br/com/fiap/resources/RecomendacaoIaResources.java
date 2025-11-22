package br.com.fiap.resources;

import br.com.fiap.beans.RecomendacaoIa;
import br.com.fiap.bo.RecomendacaoIabo;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/recomendacoes")

public class RecomendacaoIaResources {
    private RecomendacaoIabo bo = new RecomendacaoIabo();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<RecomendacaoIa> listar() throws Exception {
        return bo.selecionarBo();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void inserir(RecomendacaoIa r) throws Exception {
        bo.inserirBo(r);
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public void atualizar(RecomendacaoIa r) throws Exception {
        bo.atualizarBo(r);
    }

    @DELETE
    @Path("/{id}")
    public void deletar(@PathParam("id") int id) throws Exception {
        bo.deletarBo(id);
    }
}
