package ej4;

public class Pintura {

    double cobertura;

    public Pintura(double cobertura) {
        this.cobertura = cobertura;
    }

    public double cobertura(Forma forma) {
        return forma.area()/this.cobertura;
    }
}
