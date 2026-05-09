package Herencia;

public class TestAhorros {
    public static void main(String[] args) {
        double montoAhorrar = 100.0;

        

        Padre padre = new Padre("Juan", 9, 2);
        padre.ahorrar(montoAhorrar);
        System.out.println("PADRE: " + padre);

        System.out.println();

        Hija hija = new Hija("María", 10, 1, 20);
        hija.ahorrar(montoAhorrar);
        System.out.println("HIJA:  " + hija);

        System.out.println();

        Hijo hijo = new Hijo("Carlos", 8, 3, 15);
        hijo.ahorrar(montoAhorrar);
        System.out.println("HIJO:  " + hijo);

        System.out.println("No todos los hijos ahorran igual... y en Java eso se controla con sobreescritura");
    }
}
