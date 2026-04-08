package funda.economia.gui;

import funda.economia.dto.*;

import javax.swing.*;

public class VentanaProducto extends JFrame {

    public VentanaProducto() {

        setTitle("VentanaProducto");
        setSize(400,350);
        setLayout(null);

        JLabel titulo = new JLabel("Ingrese los siguientes datos:");
        titulo.setBounds(80,20,250,30);
        add(titulo);

        // EMPRESA
        JLabel l1 = new JLabel("Nombre de la Empresa:");
        l1.setBounds(50,60,200,20);
        add(l1);

        JTextField txtEmpresa = new JTextField();
        txtEmpresa.setBounds(50,80,280,30);
        add(txtEmpresa);

        // PRODUCTO
        JLabel l2 = new JLabel("Tipo de producto a vender:");
        l2.setBounds(50,120,200,20);
        add(l2);

        JRadioButton r1 = new JRadioButton("Camisetas");
        JRadioButton r2 = new JRadioButton("Pantalonetas");
        JRadioButton r3 = new JRadioButton("Jeans");
        JRadioButton r4 = new JRadioButton("Busos");

        r1.setBounds(50,150,150,20);
        r2.setBounds(50,170,150,20);
        r3.setBounds(50,190,150,20);
        r4.setBounds(50,210,150,20);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(r1); grupo.add(r2); grupo.add(r3); grupo.add(r4);

        add(r1); add(r2); add(r3); add(r4);

        // TALLA
        JLabel l3 = new JLabel("Talla del producto:");
        l3.setBounds(220,120,150,20);
        add(l3);

        JTextField txtTalla = new JTextField();
        txtTalla.setBounds(220,150,100,30);
        add(txtTalla);

        JButton btn = new JButton("Siguiente");
        btn.setBounds(100,260,180,40);
        add(btn);

        btn.addActionListener(e -> {

            Empresa empresa = new Empresa(txtEmpresa.getText());
            Talla talla = new Talla(Integer.parseInt(txtTalla.getText()));

            Producto producto = null;
            if(r1.isSelected()) producto = Producto.CAMISETAS;
            if(r2.isSelected()) producto = Producto.PANTALONETAS;
            if(r3.isSelected()) producto = Producto.JEANS;
            if(r4.isSelected()) producto = Producto.BUSOS;

            new VentanaValores(empresa, talla, producto);
            dispose();
        });

        setVisible(true);
    }
}