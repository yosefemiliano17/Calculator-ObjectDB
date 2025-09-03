package org.example;

public class Modelo {

    private BaseDeDatos bd;

    public Modelo() {
        this.bd = new BaseDeDatos("db/operaciones.odb");
    }

    public Operacion calcularFactorial(long valor) {

        if(valor == 0) {
            return new Operacion("factorial", 0);
        }

        Operacion operacion = bd.recuperarOperacion(new Operacion("factorial", valor));
        if(operacion != null) {
            return operacion;
        }

        long resultado = 1;

        for(int i = 1; i <= valor; i++) {
            Operacion op = new Operacion("factorial", i);
            resultado *= i;
            op.setResultado(resultado);
            if(!bd.existeOperacion(op)) {
                bd.insertarOperacion(op);
            }
        }
        return bd.recuperarOperacion(new Operacion("factorial", valor));
    }

    public Operacion calcularFibonacci(long valor) {
        if(valor <= 1) {
            Operacion base = new Operacion("fibonacci", valor);
            base.setResultado(valor);
            return base;
        }
        if(bd.existeOperacion(new Operacion("fibonacci", valor))) {
            return bd.recuperarOperacion(new Operacion("fibonacci", valor));
        }
        long fibonacci = calcularFibonacci(valor - 1).getResultado() + calcularFibonacci(valor - 2).getResultado();
        Operacion operacionActual = new Operacion("fibonacci", valor);
        operacionActual.setResultado(fibonacci);
        bd.insertarOperacion(operacionActual);
        return operacionActual;
    }

    public Operacion calcularAckerman(long valor) {
        if(bd.existeOperacion(new Operacion("ackerman", valor))) {
            return bd.recuperarOperacion(new Operacion("ackerman", valor));
        }
        Operacion operacionActual = new Operacion("ackerman", valor);
        operacionActual.setResultado(obtenerAckerman(1,valor));
        bd.insertarOperacion(operacionActual);
        return operacionActual;
    }

    public long obtenerAckerman(long valor1, long valor2) {
        long resultado = 0;
        if (valor1 == 0) {
            resultado = valor2 + 1;
        } else if (valor1 > 0 && valor2 == 0) {
            resultado = obtenerAckerman(valor1 - 1, 1);
        } else if(valor1 > 0 && valor2 > 0){
            resultado = obtenerAckerman(valor1 - 1, obtenerAckerman(valor1, valor2 - 1));
        }
        return resultado;
    }

    public void setBd(BaseDeDatos bd) {
        this.bd = bd;
    }

    public BaseDeDatos getBd() {
        return bd;
    }
}
