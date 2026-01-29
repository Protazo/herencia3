package ej1;

public class SanValentin extends Tarjeta {
    private int besos;
    public SanValentin ( String r, int k ) {
        destinatario = r;
        besos = k;
    }
    public void saludar() {
        System.out.println("Querido " + destinatario + ",");
        System.out.println("Con amor y besos,");
        for ( int j=0; j < besos; j++ )
            System.out.print("X");
        System.out.println("\n");
    }
}