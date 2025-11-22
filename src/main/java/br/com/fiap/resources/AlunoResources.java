package br.com.fiap.resources;

import br.com.fiap.beans.Aluno;
import br.com.fiap.bo.Alunobo;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.sql.SQLException;
import java.util.ArrayList;

@Path("/aluno")

public class AlunoResources {
    private Alunobo alunobo = new Alunobo();

    // Selecionar todos os alunos
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Aluno> selecionarRs() throws ClassNotFoundException, SQLException, Exception {
        return (ArrayList<Aluno>) alunobo.selecionarBo();
    }

    // Inserir aluno
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserirRs(Aluno aluno, @Context UriInfo uriInfo) throws ClassNotFoundException, SQLException, Exception {
        alunobo.inserirBo(aluno);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(Integer.toString(aluno.getRm())); // supondo que RM seja a PK
        return Response.created(builder.build()).build();
    }

    // Atualizar aluno
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarRs(Aluno aluno) throws ClassNotFoundException, SQLException, Exception {
        alunobo.atualizarBo(aluno);
        return Response.ok().build();
    }

    // Deletar aluno
    @DELETE
    @Path("/{rm}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deletarRs(@PathParam("rm") int rm) throws ClassNotFoundException, SQLException, Exception {
        alunobo.deletarBo(rm);
        return Response.ok().build();
    }
}
