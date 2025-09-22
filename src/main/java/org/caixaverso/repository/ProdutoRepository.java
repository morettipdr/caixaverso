package org.caixaverso.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.caixaverso.entity.Produto;

@ApplicationScoped
public class ProdutoRepository implements PanacheRepository<Produto> {

    public Produto findByIdAndPrazo(Long id, int prazo) {
        Produto produto = find("idProduto = ?1 and prazoMaximoMeses >= ?2 order by taxaJurosAnual desc", id, prazo).singleResult();

        if (produto == null) throw new IllegalArgumentException("Produto não encontrado para o ID e prazo fornecidos.");
        return produto;
    }
}
