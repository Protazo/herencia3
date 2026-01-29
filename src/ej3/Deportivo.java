package ej3;

public class Deportivo extends Coche{

    public Deportivo(String modelo, int cilindros) {
        super(modelo, cilindros);
    }


    public void arrancar() {
        System.out.printf("Brmmmmmm");
    }

    public void acelerar() {
        System.out.printf("Como acelera");
    }

    public void frenar() {
        System.out.printf("Clava frenos");
    }
}
