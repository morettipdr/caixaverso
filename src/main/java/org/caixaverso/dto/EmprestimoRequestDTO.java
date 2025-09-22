package org.caixaverso.dto;

import lombok.Getter;
import lombok.Setter;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(description = "Dados para solicitação de empréstimo")
public class EmprestimoRequestDTO {

    @Schema(description = "Identificador do produto de empréstimo")
    private Long idProduto;

    @Schema(description = "Valor solicitado para o empréstimo")
    private BigDecimal valorSolicitado;

    @Schema(description = "Prazo do empréstimo em meses")
    private Integer prazoMeses;
}
