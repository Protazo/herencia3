package ej4;

public class Esfera extends Forma{
    double radio;

    public Esfera(float radio, String nombre) {
        super(nombre);
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * 4 * (radio * radio);
    }

    @Override
    public String toString() {
        return "Esfera{" +
                "radio=" + radio +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
