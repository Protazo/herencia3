package ej1;

public class Aniversario extends Tarjeta {
    private int edad;

    public Aniversario ( String r, int edad) {
        destinatario = r;
        this.edad = edad;
    }
    public void saludar() {
        System.out.println("Querido " + destinatario + ",");
        System.out.println("Feliz " + edad + " Aniversario\n");
    }
}