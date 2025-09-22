package org.caixaverso.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Getter
@Setter
@Schema(description = "Informações do produto de empréstimo")
public class ProdutoDTO {

    @Schema(description = "Nome do produto de empréstimo")
    private String nome;

    @Schema(description = "Taxa de juros anual do produto")
    private BigDecimal taxaJurosAnual;

    @Schema(description = "Prazo máximo permitido em meses")
    private Integer prazoMaximoMeses;
}
