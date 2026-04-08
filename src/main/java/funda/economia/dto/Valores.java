package funda.economia.dto;

public class Valores {

    private int q;
    private double cft, cvu, pvu;

    public Valores(int q, double cft, double cvu, double pvu) {
        this.q = q;
        this.cft = cft;
        this.cvu = cvu;
        this.pvu = pvu;
    }

    public int getQ() { return q; }

    public double getCFT() { return cft; }

    public double CVT(int x) { return cvu * x; }

    public double CT(int x) { return cft + CVT(x); }

    public double IT(int x) { return pvu * x; }

    public double CFU(int x) { return cft / x; }

    public double CTU(int x) { return CT(x) / x; }

    public double utilidad(int x) {
        return IT(x) - CT(x);
    }

    public Estado estado(int x) {
        double u = utilidad(x);
        if (u > 0) return Estado.UTILIDAD;
        if (u == 0) return Estado.PUNTO_DE_EQUILIBRIO;
        return Estado.PERDIDAS;
    }
}