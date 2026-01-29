package ej1;

public class Vacaciones extends Tarjeta {
    public Vacaciones( String r ) {
        destinatario = r;
    }
    public void saludar() {
        System.out.println("Querido " + destinatario + ",");
        System.out.println("Saludos veraniegos!\n");
    }
}