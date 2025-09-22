package org.caixaverso.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.caixaverso.dto.CalculoEmprestimoDTO;
import org.caixaverso.dto.EmprestimoRequestDTO;
import org.caixaverso.dto.EmprestimoResponseDTO;
import org.caixaverso.dto.ProdutoDTO;
import org.caixaverso.entity.Produto;
import org.caixaverso.mapper.ProdutoMapper;
import org.caixaverso.repository.ProdutoRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class EmprestimoService {

    @Inject
    ProdutoRepository produtoRepository;

    @Inject
    ProdutoMapper produtoMapper;

    public EmprestimoResponseDTO simularEmprestimo(EmprestimoRequestDTO emprestimoRequestDTO) {
        EmprestimoResponseDTO emprestimoResponseDTO = new EmprestimoResponseDTO();

        Produto produtoRequerido = produtoRepository.findByIdAndPrazo(
                emprestimoRequestDTO.getIdProduto(),
                emprestimoRequestDTO.getPrazoMeses()
        );

        ProdutoDTO produtoDTO = produtoMapper.toProdutoDTO(produtoRequerido);
        emprestimoResponseDTO.setProduto(produtoDTO);

        emprestimoResponseDTO.setPrazoMeses(emprestimoRequestDTO.getPrazoMeses());
        emprestimoResponseDTO.setValorSolicitado(emprestimoRequestDTO.getValorSolicitado());

        BigDecimal taxaJurosEfetivaMensal = (produtoDTO.getTaxaJurosAnual().add(BigDecimal.ONE)).divide(new BigDecimal(12)).setScale(6, RoundingMode.HALF_UP);
        emprestimoResponseDTO.setTaxaJurosEfetivaMensal(taxaJurosEfetivaMensal);

        BigDecimal fatorJurosComposto = BigDecimal.ONE.add(taxaJurosEfetivaMensal).pow(emprestimoRequestDTO.getPrazoMeses());
        BigDecimal valorParcelaUnitaria = emprestimoRequestDTO.getValorSolicitado().multiply((fatorJurosComposto.multiply(taxaJurosEfetivaMensal)).divide(fatorJurosComposto.subtract(BigDecimal.ONE), RoundingMode.HALF_UP)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal valorTotalEmprestimo = valorParcelaUnitaria.multiply(BigDecimal.valueOf(emprestimoRequestDTO.getPrazoMeses()));

        emprestimoResponseDTO.setValorTotalComJuros(valorTotalEmprestimo);
        emprestimoResponseDTO.setParcelaMensal(valorParcelaUnitaria);

        List<CalculoEmprestimoDTO> memoriaCalculo = calcularParcelasPrice(taxaJurosEfetivaMensal, emprestimoRequestDTO.getValorSolicitado(), emprestimoRequestDTO.getPrazoMeses(), valorParcelaUnitaria);
        emprestimoResponseDTO.setMemoriaCalculo(memoriaCalculo);

        return emprestimoResponseDTO;
    }

    private List<CalculoEmprestimoDTO> calcularParcelasPrice(BigDecimal taxaJurosEfetivaMensal, BigDecimal valorSolicitado, Integer prazoMeses, BigDecimal valorParcelas){
        List<CalculoEmprestimoDTO> memoriaCalculo = new ArrayList<>();
        BigDecimal saldoDevedorInicial = valorSolicitado;
        for (int mes = 1; mes <= prazoMeses; mes++) {
            BigDecimal juros = saldoDevedorInicial.multiply(taxaJurosEfetivaMensal).setScale(2, RoundingMode.HALF_UP);
            BigDecimal amortizacao = valorParcelas.subtract(juros);
            BigDecimal saldoDevedorFinal = saldoDevedorInicial.subtract(juros).subtract(amortizacao);
            memoriaCalculo.add(new CalculoEmprestimoDTO(mes, saldoDevedorInicial, juros, amortizacao, saldoDevedorFinal));
            saldoDevedorInicial = saldoDevedorFinal;
        }
        return memoriaCalculo;
    }
}
