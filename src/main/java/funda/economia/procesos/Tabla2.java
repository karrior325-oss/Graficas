package funda.economia.procesos;

import funda.economia.dto.Valores;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Tabla2 extends JPanel {

    private Valores v;

    public Tabla2(Valores v) {
        this.v = v;
    }

    protected void paintComponent(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawString("Costos Unitarios vs Cantidad", 80, 20);
        super.paintComponent(g);

        int baseY = 300;

        int px=0, pcfu=0, pcvu=0, pctu=0;

        for (int i = 1; i <= v.getQ(); i++) {

            int x = i * 80;

            int cfu = (int) v.CFU(i);
            int cvu = (int) v.CVT(1);
            int ctu = (int) v.CTU(i);

            if(i > 1){
                g.setColor(Color.BLUE);
                g.drawLine(px, baseY - pcfu/50, x, baseY - cfu/50);

                g.setColor(Color.ORANGE);
                g.drawLine(px, baseY - pcvu/50, x, baseY - cvu/50);

                g.setColor(Color.GRAY);
                g.drawLine(px, baseY - pctu/50, x, baseY - ctu/50);
            }

            px = x;
            pcfu = cfu;
            pcvu = cvu;
            pctu = ctu;
        }
    }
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