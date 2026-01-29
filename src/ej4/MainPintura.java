package ej4;

public class MainPintura {
    static void main() {
        Pintura rojo = new Pintura(250);
        Rectangulo Rectangulo = new Rectangulo("Rectangulo", 20, 35);
        Esfera Esfera = new Esfera(15, "Esfera");
        Cilindro Cilindro = new Cilindro("Cilindro", 10, 30);

        System.out.println(Rectangulo.toString());
        System.out.println(Esfera.toString());
        System.out.println(Cilindro.toString());

        System.out.println();
        System.out.println("La cobertura del rectangulo con rojo es:");
        System.out.println(rojo.cobertura(Rectangulo));
        System.out.println("La cobertura de la esfera con rojo es:");
        System.out.println(rojo.cobertura(Esfera));
        System.out.println("La cobertura del cilindro con rojo es:");
        System.out.println(rojo.cobertura(Cilindro));
    }
}
