package ej4;

public class Cilindro extends Forma{

    double radio;
    double altura;

    public Cilindro(String nombre, float radio, float altura) {
        super(nombre);
        this.radio = radio;
        this.altura = altura;
    }

    @Override
    public double area() {
        return Math.PI * (radio * radio) * altura;
    }

    @Override
    public String toString() {
        return "Cilindro{" +
                "radio=" + radio +
                ", altura=" + altura +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
