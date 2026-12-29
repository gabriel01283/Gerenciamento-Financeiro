package model;

import java.math.BigDecimal;

public class Despesa {
    private String nome, dataDoPagamento;
    private BigDecimal valorDaDespesa;
    private int parcelas, parcelasPagas;

    // Gets
    public String getNome() {
        return nome;
    }

    public String getDataDoPagamento() {
        return dataDoPagamento;
    }

    public BigDecimal getValorDaDespesa() {
        return valorDaDespesa;
    }

    public int getParcelas() {
        return parcelas;
    }

    public int getParcelasPagas() {
        return parcelasPagas;
    }

    // Sets
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDataDoPagamento(String dataDoPagamento) {
        this.dataDoPagamento = dataDoPagamento;
    }

    public void setValorDaDespesa(BigDecimal valorDaDespesa) {
        this.valorDaDespesa = valorDaDespesa;
    }

    public void setParcelas(int parcelas) {
        if (parcelas <= 0 || parcelas < parcelasPagas) {
            throw new IllegalArgumentException(
                    "A quantidade de parcelas é inválida."
            );
        }

        this.parcelas = parcelas;
    }

    public void setParcelasPagas(int parcelasPagas) {
        if (parcelasPagas < 0 || parcelasPagas > parcelas) {
            throw new IllegalArgumentException(
                    "A quantidade de parcelas pagas é inválida."
            );
        }

        this.parcelasPagas = parcelasPagas;
    }

    // Calcula quantas parcelas ainda faltam
    public int getParcelasRestantes() {
        return parcelas - parcelasPagas;
    }

    // Calcula o valor de uma parcela pelo número dela
    public BigDecimal getValorDaParcela(int numeroDaParcela) {
        verificarDadosParaCalculo();

        if (numeroDaParcela <= 0 || numeroDaParcela > parcelas) {
            throw new IllegalArgumentException(
                    "Número da parcela inválido."
            );
        }

        BigDecimal total = valorDaDespesa.setScale(
                2, java.math.RoundingMode.UNNECESSARY
        );

        BigDecimal valorBase = total.divide(
                BigDecimal.valueOf(parcelas),
                2,
                java.math.RoundingMode.DOWN
        );

        if (numeroDaParcela == parcelas) {
            BigDecimal valorDasAnteriores = valorBase.multiply(
                    BigDecimal.valueOf(parcelas - 1)
            );

            return total.subtract(valorDasAnteriores);
        }

        return valorBase;
    }

    // Calcula quanto ainda falta pagar
    public BigDecimal getValorRestante() {
        verificarDadosParaCalculo();

        if (parcelasPagas == parcelas) {
            return BigDecimal.ZERO;
        }

        BigDecimal valorBase = getValorDaParcela(1);

        BigDecimal totalPago = valorBase.multiply(
                BigDecimal.valueOf(parcelasPagas)
        );

        return valorDaDespesa.subtract(totalPago);
    }

    // Confere os dados necessários antes dos cálculos
    private void verificarDadosParaCalculo() {
        if (valorDaDespesa == null
                || valorDaDespesa.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalStateException(
                    "Defina um valor de despesa maior que zero."
            );
        }

        if (parcelas <= 0) {
            throw new IllegalStateException(
                    "Defina a quantidade de parcelas."
            );
        }
    }

}