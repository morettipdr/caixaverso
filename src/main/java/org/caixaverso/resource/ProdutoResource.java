package org.caixaverso.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import org.caixaverso.dto.ProdutoDTO;
import org.caixaverso.entity.Produto;
import org.caixaverso.service.ProdutoService;

@Path("/produto")
public class ProdutoResource {

    @Inject
    ProdutoService produtoService;

    @POST
    public Response criarProduto(ProdutoDTO produtoDTO) {
        return Response.ok().entity(produtoService.criarProduto(produtoDTO)).build();
    }
}
