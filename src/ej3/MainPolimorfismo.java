package ej3;

public class MainPolimorfismo {
    static void main() {

        Coche coche1;
        coche1 = new Coche("Ford", 4);
        System.out.println(coche1.toString());
        coche1.acelerar();
        System.out.println();
        coche1 = new Deportivo("Ford", 4);
        System.out.println(coche1.toString());
        coche1.acelerar();
        System.out.println();
        coche1 = new Turismo("Ford", 4);
        System.out.println(coche1.toString());
        coche1.acelerar();
        System.out.println();
        coche1 = new Todoterreno("Ford", 4);
        System.out.println(coche1.toString());
        coche1.acelerar();
    }
}
