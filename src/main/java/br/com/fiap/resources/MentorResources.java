package br.com.fiap.resources;

import br.com.fiap.beans.Mentor;
import br.com.fiap.bo.Mentorbo;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/mentores") // endpoint base
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class MentorResources {

    private final Mentorbo mentorBo = new Mentorbo();

    @GET
    public List<Mentor> listar() throws Exception {
        return mentorBo.selecionarBo();
    }

    @POST
    public Response inserir(Mentor mentor) throws Exception {
        mentorBo.inserirBo(mentor);
        return Response.status(Response.Status.CREATED)
                .entity("Mentor inserido com sucesso!")
                .build();
    }

    @PUT
    public Response atualizar(Mentor mentor) throws Exception {
        mentorBo.atualizarBo(mentor);
        return Response.ok("Mentor atualizado com sucesso!").build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") int idMentor) throws Exception {
        mentorBo.deletarBo(idMentor);
        return Response.ok("Mentor deletado com sucesso! ID: " + idMentor).build();
    }
}
