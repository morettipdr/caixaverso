package org.caixaverso.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.caixaverso.dto.ProdutoDTO;
import org.caixaverso.entity.Produto;
import org.caixaverso.mapper.ProdutoMapper;
import org.caixaverso.repository.ProdutoRepository;

@ApplicationScoped
public class ProdutoService {

    @Inject
    ProdutoRepository produtoRepository;

    @Inject
    ProdutoMapper produtoMapper;

    @Transactional
    public Produto criarProduto(ProdutoDTO produtoDTO) {
        Produto produto = produtoMapper.toProduto(produtoDTO);
        produtoRepository.persist(produto);
        return produto;
    }
}
