package br.com.fiap.resources;
import br.com.fiap.beans.AvaliacaoCurso;
import br.com.fiap.bo.AvaliacaoCursobo;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/avaliacoes")

public class AvaliacaoCursoResources {
    private AvaliacaoCursobo bo = new AvaliacaoCursobo();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<AvaliacaoCurso> listar() throws Exception {
        return bo.selecionarBo();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void inserir(AvaliacaoCurso a) throws Exception {
        bo.inserirBo(a);
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public void atualizar(AvaliacaoCurso a) throws Exception {
        bo.atualizarBo(a);
    }

    @DELETE
    @Path("/{id}")
    public void deletar(@PathParam("id") int id) throws Exception {
        bo.deletarBo(id);
    }
}
