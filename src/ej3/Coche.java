package ej3;

public class Coche {

    String modelo;
    boolean motor = true;
    int ruedas = 4;
    int cilindros;

    public Coche(String modelo, int cilindros) {
        this.modelo = modelo;
        this.cilindros = cilindros;
    }

    public String getModelo() {
        return modelo;
    }

    public int getRuedas() {
        return ruedas;
    }

    public boolean isMotor() {
        return motor;
    }

    public int getCilindros() {
        return cilindros;
    }

    public void arrancar() {
        System.out.printf("Estas arrancando...");
    }

    public void acelerar() {
        System.out.printf("Estas acelerando");
    }

    public void frenar() {
        System.out.printf("Estas frenando");
    }

    @Override
    public String toString() {
        return "Coche{" +
                "modelo='" + modelo + '\'' +
                ", motor=" + motor +
                ", ruedas=" + ruedas +
                ", cilindros=" + cilindros +
                '}';
    }
}
