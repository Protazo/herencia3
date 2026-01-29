package ej3;

public class Todoterreno extends Coche{

    public Todoterreno(String modelo, int cilindros) {
        super(modelo, cilindros);
    }

    public void arrancar() {
        System.out.printf("Estas arrancando...");
    }

    public void acelerar() {
        System.out.printf("Estas acelerando pero con potencia");
    }

    public void frenar() {
        System.out.printf("Estas frenando");
    }
}
