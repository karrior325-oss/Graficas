package funda.economia.gui;

import funda.economia.dto.*;

import javax.swing.*;

public class VentanaValores extends JFrame {

    public VentanaValores(Empresa empresa, Talla talla, Producto producto) {

        setTitle("VentanaValores");
        setSize(450,350);
        setLayout(null);

        JLabel titulo = new JLabel("Ingrese los siguientes datos para graficar:");
        titulo.setBounds(80,20,300,30);
        add(titulo);

        JLabel l1 = new JLabel("Unidades Producidas/Vendidas:");
        l1.setBounds(30,70,200,20);
        add(l1);

        JTextField q = new JTextField();
        q.setBounds(30,90,150,30);
        add(q);

        JLabel l2 = new JLabel("Costos Fijos Totales (CFT):");
        l2.setBounds(220,70,200,20);
        add(l2);

        JTextField cft = new JTextField();
        cft.setBounds(220,90,150,30);
        add(cft);

        JLabel l3 = new JLabel("Costo Variable Unitario (CVU):");
        l3.setBounds(30,140,200,20);
        add(l3);

        JTextField cvu = new JTextField();
        cvu.setBounds(30,160,150,30);
        add(cvu);

        JLabel l4 = new JLabel("Precio de Venta Unitario (PVU):");
        l4.setBounds(220,140,200,20);
        add(l4);

        JTextField pvu = new JTextField();
        pvu.setBounds(220,160,150,30);
        add(pvu);

        JButton btn = new JButton("Graficar");
        btn.setBounds(130,240,180,40);
        add(btn);

        btn.addActionListener(e -> {

            Valores v = new Valores(
                    Integer.parseInt(q.getText()),
                    Double.parseDouble(cft.getText()),
                    Double.parseDouble(cvu.getText()),
                    Double.parseDouble(pvu.getText())
            );

            new VentanaGraficas(empresa, talla, producto, v);
            dispose();
        });

        setVisible(true);
    }
}