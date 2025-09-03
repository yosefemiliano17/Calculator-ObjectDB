package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class Vista extends JFrame {

    private JTextField campoTexto;
    private JButton fibonacciBtn, factorialBtn, ackermanBtn, limpiarBtn;
    private JLabel resultadoLbl, ingresaTextoLbl;
    private JPanel panelBotones, panelTexto, panelSuperior;

    public Vista() {
        super("Vista");
        this.campoTexto = new JTextField();
        this.fibonacciBtn = new JButton("Fibonacci");
        this.ackermanBtn = new JButton("Ackerman");
        this.factorialBtn = new JButton("Factorial");
        this.limpiarBtn = new JButton("Limpiar");
        this.resultadoLbl = new JLabel("Resultado: Sin resultado");
        this.ingresaTextoLbl = new JLabel("Ingresa un valor:");
        this.panelBotones = new JPanel();
        this.panelTexto = new JPanel();
        this.panelSuperior = new JPanel();
        hazInterfaz();
    }

    private void hazInterfaz() {
        this.setSize(500, 300);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLayout(new BorderLayout());
        this.panelTexto.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        this.campoTexto.setPreferredSize(new Dimension(150, 25));
        this.panelTexto.add(ingresaTextoLbl);
        this.panelTexto.add(campoTexto);
        this.panelTexto.setBorder(new EmptyBorder(20, 0, 10, 0));
        this.panelSuperior.setLayout(new BoxLayout(this.panelSuperior, BoxLayout.Y_AXIS));
        this.panelSuperior.add(panelTexto);
        this.panelSuperior.add(Box.createVerticalStrut(15));
        this.resultadoLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        this.panelSuperior.add(resultadoLbl);
        this.panelSuperior.setBorder(new EmptyBorder(0, 0, 20, 0));
        this.panelBotones.setLayout(new GridLayout(2, 2, 15, 15));
        this.panelBotones.add(factorialBtn);
        this.panelBotones.add(fibonacciBtn);
        this.panelBotones.add(ackermanBtn);
        this.panelBotones.add(limpiarBtn);
        this.panelBotones.setBorder(new EmptyBorder(20, 30, 30, 30));
        this.add(panelSuperior, BorderLayout.NORTH);
        this.add(panelBotones, BorderLayout.SOUTH);
        this.setVisible(true);
    }

    public void agregaEscuchadores(ActionListener c) {
        fibonacciBtn.addActionListener(c);
        factorialBtn.addActionListener(c);
        ackermanBtn.addActionListener(c);
        limpiarBtn.addActionListener(c);
    }

    public long recuperarValor() {
        long valor = 0;
        try {
            valor = Long.parseLong(campoTexto.getText());
        }catch (NumberFormatException e){
            JOptionPane.showMessageDialog(
                    null,
                    "El valor ingresado no es un número válido.",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE
            );
        }
        return valor;
    }

    public void mostrarResultado(Operacion op) {
        this.resultadoLbl.setText("Resultado: " + op.getResultado());
    }

    public void limpiarInterfaz() {
        this.resultadoLbl.setText("Resultado: Sin resultado");
        this.campoTexto.setText("");
    }

    public JTextField getCampoTexto() {
        return campoTexto;
    }

    public JButton getFibonacciBtn() {
        return fibonacciBtn;
    }

    public JButton getFactorialBtn() {
        return factorialBtn;
    }

    public JButton getAckermanBtn() {
        return ackermanBtn;
    }

    public JButton getLimpiarBtn() {
        return limpiarBtn;
    }

    public JLabel getResultadoLbl() {
        return resultadoLbl;
    }

    public JLabel getIngresaTextoLbl() {
        return ingresaTextoLbl;
    }

    public JPanel getPanelBotones() {
        return panelBotones;
    }

    public JPanel getPanelTexto() {
        return panelTexto;
    }

    public void setCampoTexto(JTextField campoTexto) {
        this.campoTexto = campoTexto;
    }

    public void setFibonacciBtn(JButton fibonacciBtn) {
        this.fibonacciBtn = fibonacciBtn;
    }

    public void setFactorialBtn(JButton factorialBtn) {
        this.factorialBtn = factorialBtn;
    }

    public void setAckermanBtn(JButton ackermanBtn) {
        this.ackermanBtn = ackermanBtn;
    }

    public void setLimpiarBtn(JButton limpiarBtn) {
        this.limpiarBtn = limpiarBtn;
    }

    public void setResultadoLbl(JLabel resultadoLbl) {
        this.resultadoLbl = resultadoLbl;
    }

    public void setIngresaTextoLbl(JLabel ingresaTextoLbl) {
        this.ingresaTextoLbl = ingresaTextoLbl;
    }

    public void setPanelBotones(JPanel panelBotones) {
        this.panelBotones = panelBotones;
    }

    public void setPanelTexto(JPanel panelTexto) {
        this.panelTexto = panelTexto;
    }
}
