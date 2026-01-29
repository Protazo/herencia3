package ej3;

public class Turismo extends Coche{

    public Turismo(String modelo, int cilindros) {
        super(modelo, cilindros);
    }

    public void arrancar() {
        System.out.printf("Poco a poco va arrancando");
    }

    public void acelerar() {
        System.out.printf("Aceleras lentamente");
    }

    public void frenar() {
        System.out.printf("Tardas en frenar");
    }
}
