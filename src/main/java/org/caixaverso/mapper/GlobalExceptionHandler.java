package org.caixaverso.mapper;

import io.quarkus.logging.Log;
import jakarta.persistence.EntityNotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class GlobalExceptionHandler implements ExceptionMapper<Exception> {

    @Override
    public Response toResponse(Exception exception) {
        Log.info("Mapeando a exceção: " + exception.getClass().getName());

        if(exception instanceof IllegalArgumentException){
            Log.error("Um erro ocorreu", exception);
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(exception.getMessage())
                    .build();
        }

        if(exception instanceof EntityNotFoundException){
            Log.error("A entidade não foi encontrada", exception);
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Não há produto para esse juros e prazo")
                    .build();
        }

        Log.error("An unexpected error occurred", exception);
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(exception.getMessage())
                .build();
    }
}
