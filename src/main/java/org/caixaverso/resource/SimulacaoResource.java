package org.caixaverso.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import org.caixaverso.dto.EmprestimoRequestDTO;
import org.caixaverso.dto.EmprestimoResponseDTO;
import org.caixaverso.service.EmprestimoService;

@Path("/simulacao")
public class SimulacaoResource {

    @Inject
    EmprestimoService emprestimoService;

    @POST
    public Response simularEmprestimo(EmprestimoRequestDTO emprestimoRequestDTO) {
        return Response.ok().entity(emprestimoService.simularEmprestimo(emprestimoRequestDTO)).build();
    }
}
