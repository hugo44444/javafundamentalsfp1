package org.example;

/**
 * Prueba de la Tarea 4: diferencia entre llamar a un metodo
 * normal (con objeto) y a un metodo estatico (con la clase).
 *
 * @author Hugo
 */
public class StaticTest {
    public static void main(String[] args) {
        // Calculator: hay que crear un objeto con new
        Calculator calc = new Calculator();
        System.out.println("Calculator  sum(2, 3) = " + calc.sum(2, 3));

        // Calculator2: los metodos son estaticos, se llaman con el nombre de la clase
        System.out.println("Calculator2 sum(2, 3) = " + Calculator2.sum(2, 3));
        System.out.println("Calculator2 sum(2.5, 1.5) = " + Calculator2.sum(2.5, 1.5));
        System.out.println("Calculator2 square(4) = " + Calculator2.square(4));
        System.out.println("Calculator2 square(1.5f) = " + Calculator2.square(1.5f));
        System.out.println("Calculator2 exponential(2, 5) = " + Calculator2.exponential(2, 5));
        System.out.println("Calculator2.PI = " + Calculator2.PI);
    }
}