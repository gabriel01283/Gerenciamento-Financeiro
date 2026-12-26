package model;

import java.math.BigDecimal;

public class Receita {
    private BigDecimal salario;
    private String dataDoPagamento;
    private String id;

    // Gets
    public BigDecimal getSalario() {
        return salario;
    }

    public String getDataDoPagamento() {
        return dataDoPagamento;
    }

    public String getId(){
        return id;
    }

    // Sets
    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public void setDataDoPagamento(String dataDoPagamento) {
        this.dataDoPagamento = dataDoPagamento;
    }

    public void setId(String id) {
        this.id = id;
    }

    // ToString
    @Override
    public String toString() {
        return "Salario: " + salario + "\n" +
                "Data do pagamento: " + dataDoPagamento + "\n" +
                "Id: " + id;
    }
}
