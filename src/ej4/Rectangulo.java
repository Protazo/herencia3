package ej4;

public class Rectangulo extends Forma{

    double longitud;
    double ancho;

    public Rectangulo(String nombre, float ancho, float longitud) {
        super(nombre);
        this.ancho = ancho;
        this.longitud = longitud;
    }

    @Override
    public double area() {
        return this.longitud*this.ancho;
    }

    @Override
    public String toString() {
        return "Rectangulo{" +
                "longitud=" + longitud +
                ", ancho=" + ancho +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
