package ej1;

public class CardTester {
    public static void main(String[] args) {

        Tarjeta card = new Vacaciones("amy");
        card.saludar();

        card = new SanValentin("bob", 3);
        card.saludar();

        card = new Aniversario("cindy", 15);
        card.saludar();

        // En el ultimo de aniversario la edad no hace nada porque esta mal puesto en la clase
        // pone 'edad=edad' y tendria que ser 'this.edad=edad' pero por lo demás, en cada clase
        // el método saludar es diferente.

        Tarjeta c;
        Aniversario b;
        SanValentin v;
        Vacaciones h;
        c = new SanValentin("Debby", 8);
        c = new Aniversario("f", 5);
        v = new SanValentin("Fiona", 3);

    }
}
