package funda.economia.procesos;

import funda.economia.dto.Valores;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Tabla1 extends JPanel {

    private Valores v;

    public Tabla1(Valores v) {
        this.v = v;
    }

    protected void paintComponent(Graphics g) {

        g.setColor(Color.BLACK);
        g.drawString("Costos e Ingresos Totales vs Cantidad", 80, 20);
        super.paintComponent(g);

        int baseY = 300;

        int prevX=0, prevCFT=0, prevCVT=0, prevCT=0, prevIT=0;

        for (int i = 1; i <= v.getQ(); i++) {

            int x = i * 80;

            int cft = (int) v.getCFT();
            int cvt = (int) v.CVT(i);
            int ct = (int) v.CT(i);
            int it = (int) v.IT(i);

            if(i > 1){
                g.setColor(Color.ORANGE);
                g.drawLine(prevX, baseY - prevCFT/200, x, baseY - cft/200);

                g.setColor(Color.GRAY);
                g.drawLine(prevX, baseY - prevCVT/200, x, baseY - cvt/200);

                g.setColor(Color.YELLOW);
                g.drawLine(prevX, baseY - prevCT/200, x, baseY - ct/200);

                g.setColor(Color.BLUE);
                g.drawLine(prevX, baseY - prevIT/200, x, baseY - it/200);
            }

            prevX = x;
            prevCFT = cft;
            prevCVT = cvt;
            prevCT = ct;
            prevIT = it;
        }

    }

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
}