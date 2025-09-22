package org.caixaverso.mapper;

import org.caixaverso.dto.ProdutoDTO;
import org.caixaverso.entity.Produto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "cdi")
public interface ProdutoMapper {

    Produto toProduto(ProdutoDTO produto);

    ProdutoDTO toProdutoDTO(Produto produto);
}
