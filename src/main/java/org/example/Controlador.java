package org.example;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Controlador implements ActionListener {

    private Vista vista;

    private Modelo modelo;

    public Controlador(Vista vista, Modelo modelo) {
        this.vista = vista;
        this.modelo = modelo;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == vista.getAckermanBtn()) {
            long valor = vista.recuperarValor();
            vista.mostrarResultado(modelo.calcularAckerman(valor));
            return;
        }
        if(e.getSource() == vista.getFactorialBtn()) {
            long valor = vista.recuperarValor();
            vista.mostrarResultado(modelo.calcularFactorial(valor));
            return;
        }
        if(e.getSource() == vista.getFibonacciBtn()) {
            long valor = vista.recuperarValor();
            vista.mostrarResultado(modelo.calcularFibonacci(valor));
            return;
        }
        if(e.getSource() == vista.getLimpiarBtn()) {
            vista.limpiarInterfaz();
        }
    }

    public Vista getVista() {
        return vista;
    }

    public Modelo getModelo() {
        return modelo;
    }

    public void setVista(Vista vista) {
        this.vista = vista;
    }

    public void setModelo(Modelo modelo) {
        this.modelo = modelo;
    }

}
