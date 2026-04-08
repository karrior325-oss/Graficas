package funda.economia.gui;

import funda.economia.dto.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaTablaCompleta extends JFrame {

    public VentanaTablaCompleta(Empresa empresa, Talla talla, Producto producto, Valores v) {

        setTitle("Tabla Completa");
        setSize(1000,600);
        setLayout(new BorderLayout());

        // 🔝 PANEL SUPERIOR
        JPanel top = new JPanel(new GridLayout(3,1));

        JLabel nombre = new JLabel("Empresa: " + empresa.getNombre(), JLabel.CENTER);
        JLabel productoLabel = new JLabel("Producto: " + producto, JLabel.CENTER);
        JLabel tallaLabel = new JLabel("Talla: " + talla.getTalla(), JLabel.CENTER);

        nombre.setFont(new Font("Arial", Font.BOLD, 16));
        productoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        tallaLabel.setFont(new Font("Arial", Font.BOLD, 14));

        top.add(nombre);
        top.add(productoLabel);
        top.add(tallaLabel);

        add(top, BorderLayout.NORTH);

        // 🔥 TABLA PRINCIPAL
        String[] columnas = {
                "Q","CFT","CFU","CVT","CVU","CT","CTU","PVU","IT","UTILIDAD/PERDIDA","ESTADO"
        };

        DefaultTableModel modelo = new DefaultTableModel(columnas,0);

        for(int i=1;i<=v.getQ();i++){

            double utilidad = v.utilidad(i);

            modelo.addRow(new Object[]{
                    i,
                    v.getCFT(),
                    v.CFU(i),
                    v.CVT(i),
                    v.CVT(1), // CVU
                    v.CT(i),
                    v.CTU(i),
                    v.IT(1), // PVU
                    v.IT(i),
                    utilidad,
                    v.estado(i)
            });
        }

        JTable tabla = new JTable(modelo);

        // 🔥 TABLA DE SIGNIFICADOS
        String[] col2 = {"SIGLA","SIGNIFICADO"};

        DefaultTableModel modelo2 = new DefaultTableModel(col2,0);

        modelo2.addRow(new Object[]{"Q","Unidades Producidas/Vendidas"});
        modelo2.addRow(new Object[]{"CFT","Costos Fijos Totales"});
        modelo2.addRow(new Object[]{"CFU","Costo Fijo Unitario"});
        modelo2.addRow(new Object[]{"CVT","Costo Variable Total"});
        modelo2.addRow(new Object[]{"CVU","Costo Variable Unitario"});
        modelo2.addRow(new Object[]{"CT","Costo Total"});
        modelo2.addRow(new Object[]{"CTU","Costo Total Unitario"});
        modelo2.addRow(new Object[]{"PVU","Precio de Venta Unitario"});
        modelo2.addRow(new Object[]{"IT","Ingreso Total"});
        modelo2.addRow(new Object[]{"UTILIDAD/PERDIDA","IT - CT"});
        modelo2.addRow(new Object[]{"ESTADO","Ganancia, Equilibrio o Pérdida"});

        JTable tabla2 = new JTable(modelo2);

        // 🔥 PANEL CENTRAL CON LAS DOS TABLAS
        JPanel panelTablas = new JPanel(new GridLayout(2,1));

        panelTablas.add(new JScrollPane(tabla));
        panelTablas.add(new JScrollPane(tabla2));

        add(panelTablas, BorderLayout.CENTER);

        // 🔘 BOTÓN VOLVER
        JButton inicio = new JButton("Inicio");
        add(inicio, BorderLayout.SOUTH);

        inicio.addActionListener(e -> {
            new VentanaProducto();
            dispose();
        });

        setVisible(true);
    }
}