package ej4;

public class Forma {
    String nombre;

    public double area() {
        return 0;
    }

    public Forma(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Forma{" +
                "nombre='" + nombre + '\'' +
                '}';
    }
}
