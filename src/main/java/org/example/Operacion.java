package org.example;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

@Entity
public class Operacion {

    @EmbeddedId
    private OperacionId id;
    private long resultado;

    public Operacion(String operacion, long valor) {
        this.id = new OperacionId(operacion, valor);
    }

    public Operacion() {}

    public OperacionId getId() {
        return id;
    }

    public String getOperacion() {
        return id.getOperacion();
    }

    public long getValor() {
        return id.getValor();
    }

    public long getResultado() {
        return resultado;
    }

    public void setOperacion(String operacion) {
        this.id.setOperacion(operacion);
    }

    public void setValor(long valor) {
        this.id.setValor(valor);
    }

    public void setResultado(long resultado) {
        this.resultado = resultado;
    }

    public void setId(OperacionId id) {
        this.id = id;
    }
}
