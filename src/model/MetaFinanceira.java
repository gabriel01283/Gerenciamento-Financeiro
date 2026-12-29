package model;

import java.math.BigDecimal;

public class MetaFinanceira {

    private BigDecimal meta;
    private BigDecimal valorGuardado = BigDecimal.ZERO;


    // Gets
    public BigDecimal getMeta() {
        return meta;
    }

    public BigDecimal getValorGuardado() {
        return valorGuardado;
    }

    // Sets
    public void setMeta(BigDecimal meta) {
        if (meta == null || meta.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "A meta deve ser maior que zero."
            );
        }

        this.meta = meta;
    }

    // Adiciona um valor ao total guardado para a meta
    public void guardarValor(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "O valor a guardar deve ser maior que zero."
            );
        }

        valorGuardado = valorGuardado.add(valor);
    }

    // Calcula quanto ainda falta para atingir a meta
    public BigDecimal getQuantidadeParaAtingirMeta() {
        verificarMetaDefinida();

        BigDecimal restante = meta.subtract(valorGuardado);

        if (restante.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO;
        }

        return restante;
    }

    // Verifica se o total guardado atingiu ou ultrapassou a meta
    public boolean isMetaConcluida() {
        verificarMetaDefinida();

        return valorGuardado.compareTo(meta) >= 0;
    }


    // Confere se uma meta foi informada antes dos cálculos
    private void verificarMetaDefinida() {
        if (meta == null) {
            throw new IllegalStateException(
                    "Defina o valor da meta antes de fazer o cálculo."
            );
        }
    }

    @Override
    public String toString() {
        return "Meta: " + meta + "\n" +
                "Valor guardado: " + valorGuardado + "\n" +
                "Quantidade para atingir a meta: " +
                getQuantidadeParaAtingirMeta() + "\n" +
                "Meta concluída: " + isMetaConcluida();
    }
}