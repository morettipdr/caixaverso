package org.caixaverso.dto;

import lombok.Getter;
import lombok.Setter;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Schema(description = "Resposta detalhada da simulação de empréstimo")
public class EmprestimoResponseDTO {

    @Schema(description = "Produto de empréstimo selecionado")
    private ProdutoDTO produto;

    @Schema(description = "Valor solicitado para o empréstimo")
    private BigDecimal valorSolicitado;

    @Schema(description = "Prazo do empréstimo em meses")
    private Integer prazoMeses;

    @Schema(description = "Taxa de juros efetiva mensal aplicada")
    private BigDecimal taxaJurosEfetivaMensal;

    @Schema(description = "Valor total a ser pago com juros")
    private BigDecimal valorTotalComJuros;

    @Schema(description = "Valor da parcela mensal do empréstimo")
    private BigDecimal parcelaMensal;

    @Schema(description = "Memória de cálculo detalhando cada mês do empréstimo")
    private List<CalculoEmprestimoDTO> memoriaCalculo;
}
