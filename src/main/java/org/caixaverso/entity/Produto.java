package org.caixaverso.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "PRODUTO")
@Getter
@Setter public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "NU_PRODUTO", nullable = false)
    private Long idProduto;

    @Column(name = "NOME", nullable = false)
    private String nome;

    @Column(name = "TAXA_JUROS", nullable = false)
    private BigDecimal taxaJurosAnual;

    @Column(name = "PRAZO", nullable = false)
    private BigDecimal prazoMaximoMeses;
}
