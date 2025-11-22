package br.com.fiap.resources;

import br.com.fiap.beans.Curso;
import br.com.fiap.bo.Cursobo;
import br.com.fiap.excecoes.ExcecoesProjeto;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/cursos")

public class CursoResources {
    private Cursobo bo = new Cursobo();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Curso> listar() throws Exception {
        return bo.selecionarBo();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void inserir(Curso c) throws Exception {
        try {
            bo.inserirBo(c);
        } catch (Exception e) {
            throw new ExcecoesProjeto(e);
        }
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public void atualizar(Curso c) throws Exception {
        bo.atualizarBo(c);
    }

    @DELETE
    @Path("/{id}")
    public void deletar(@PathParam("id") int id) throws Exception {
        bo.deletarBo(id);
    }
}
