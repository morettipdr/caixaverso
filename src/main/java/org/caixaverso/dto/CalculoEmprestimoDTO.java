package org.caixaverso.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@Schema(description = "Detalhes do cálculo do empréstimo para cada mês")
public class CalculoEmprestimoDTO {

    @Schema(description = "Número do mês do empréstimo")
    private Integer mes;

    @Schema(description = "Saldo devedor no início do mês")
    private BigDecimal saldoDevedorInicial;

    @Schema(description = "Valor dos juros do mês")
    private BigDecimal juros;

    @Schema(description = "Valor da amortização do mês")
    private BigDecimal amortizacao;

    @Schema(description = "Saldo devedor ao final do mês")
    private BigDecimal saldoDevedorFinal;
}
