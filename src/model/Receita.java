package model;

import java.math.BigDecimal;

public class Receita {
    private BigDecimal salario = BigDecimal.ZERO;
    private BigDecimal valorRecebidoDoEmprestimo = BigDecimal.ZERO;
    private String dataDoPagamento;
    private String id;
    private boolean recebida;


    // Gets
    public BigDecimal getSalario() {
        return salario;
    }

    public BigDecimal getValorRecebidoDoEmprestimo() {
        return valorRecebidoDoEmprestimo;
    }

    public String getDataDoPagamento() {
        return dataDoPagamento;
    }

    public String getId() {
        return id;
    }

    public boolean isRecebida() {
        return recebida;
    }

    // Sets
    public void setSalario(BigDecimal salario) {
        if (salario == null || salario.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O salário não pode ser nulo ou negativo."
            );
        }

        this.salario = salario;
    }

    public void setValorRecebidoDoEmprestimo(
            BigDecimal valorRecebidoDoEmprestimo
    ) {
        if (valorRecebidoDoEmprestimo == null
                || valorRecebidoDoEmprestimo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O valor do empréstimo não pode ser nulo ou negativo."
            );
        }

        this.valorRecebidoDoEmprestimo = valorRecebidoDoEmprestimo;
    }

    public void setDataDoPagamento(String dataDoPagamento) {
        this.dataDoPagamento = dataDoPagamento;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setRecebida(boolean recebida) {
        this.recebida = recebida;
    }

    // Soma os valores cadastrados nesta receita
    public BigDecimal getValorTotal() {
        return salario.add(valorRecebidoDoEmprestimo);
    }

    @Override
    public String toString() {
        return "ID: " + id + "\n" +
                "Salário: R$ " + salario + "\n" +
                "Empréstimo recebido: R$ " + valorRecebidoDoEmprestimo + "\n" +
                "Valor total: R$ " + getValorTotal() + "\n" +
                "Data do pagamento: " + dataDoPagamento + "\n" +
                "Recebida: " + (recebida ? "Sim" : "Não");
    }
}