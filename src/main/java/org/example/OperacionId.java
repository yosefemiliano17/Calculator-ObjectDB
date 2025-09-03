package org.example;

import jakarta.persistence.Embeddable;

@Embeddable
public class OperacionId  {

    private String operacion;
    private long valor;

    public OperacionId(){}

    public OperacionId(String operacion, long valor) {
        this.operacion = operacion;
        this.valor = valor;
    }

    public long getValor() {
        return valor;
    }

    public String getOperacion() {
        return operacion;
    }

    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }

    public void setValor(long valor) {
        this.valor = valor;
    }
}
