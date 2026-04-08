package funda.economia.gui;

import funda.economia.dto.*;
import funda.economia.procesos.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaGraficas extends JFrame {

    public VentanaGraficas(Empresa empresa, Talla talla, Producto producto, Valores v) {

        setTitle("Graficas");
        setSize(900,600);
        setLayout(new BorderLayout());

        JPanel contenedor = new JPanel(new GridLayout(2,1));

        // 🔹 PANEL 1 (Grafica + tabla)
        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new Tabla1(v), BorderLayout.CENTER);
        panel1.add(crearTabla1(v), BorderLayout.EAST);

        // 🔹 PANEL 2 (Grafica + tabla)
        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new Tabla2(v), BorderLayout.CENTER);
        panel2.add(crearTabla2(v), BorderLayout.EAST);

        contenedor.add(panel1);
        contenedor.add(panel2);

        add(contenedor, BorderLayout.CENTER);

        // 🔘 BOTÓN
        JButton btn = new JButton("Ver Tabla Completa");
        add(btn, BorderLayout.SOUTH);

        btn.addActionListener(e -> {
            new VentanaTablaCompleta(empresa, talla, producto, v);
            dispose();
        });

        setVisible(true);
    }

    // 📊 TABLA 1
    private JScrollPane crearTabla1(Valores v){

        String[] col = {"Q","CFT","CVT","CT","IT"};
        DefaultTableModel m = new DefaultTableModel(col,0);

        for(int i=1;i<=v.getQ();i++){
            m.addRow(new Object[]{
                    i,
                    v.getCFT(),
                    v.CVT(i),
                    v.CT(i),
                    v.IT(i)
            });
        }

        JTable t = new JTable(m);
        return new JScrollPane(t);
    }

    // 📊 TABLA 2
    private JScrollPane crearTabla2(Valores v){

        String[] col = {"Q","CFU","CVU","CTU"};
        DefaultTableModel m = new DefaultTableModel(col,0);

        for(int i=1;i<=v.getQ();i++){
            m.addRow(new Object[]{
                    i,
                    v.CFU(i),
                    v.CVT(1),
                    v.CTU(i)
            });
        }

        JTable t = new JTable(m);
        return new JScrollPane(t);
    }
}