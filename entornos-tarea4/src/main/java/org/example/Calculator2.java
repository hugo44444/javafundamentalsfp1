package org.example;

/**
 * Tarea 4: copia de la clase Calculator con todos los metodos estaticos.
 *
 * @author Hugo
 * @created 11/3/2026
 */
public class Calculator2 {
    /**
     * "final"
     * A final decorated variable can not be modified its value.
     * On the other hand, a final variable can only
     * be initialized once.
     * "static"
     * Static variables belong to the class, not to the objects.
     * The variable "PI" should not depend on
     * any specific object, and in the memory should
     * only exist one copy.
     */
    public static final float PI = 3.14f;

    // variable de objeto (NO estatica): cada objeto tiene la suya
    int size = 23;

    public static void doNothing(){}

    public static int sum(int num1, int num2){
        //size++;  -> error: un metodo estatico no puede usar una variable de objeto
        return num1 + num2;
    }
    public static double sum(double num1, double num2){
        return num1 + num2;
    }
    /**
     * Creation of a method or algorithm which
     * receives a number as parameter and
     * return the square of the number as
     * result
     */
    public static int square(int num){
        return num * num;
    }
    public static float square(float num){
        return num * num;
    }
    /**
     * Generalization:
     * Design an algorithm that is able to
     * calculate the exponential of any number
     */
    public static float exponential(float base, int exponent){
        float result = 1;
        for (int i = 0; i < exponent; i++) {
            result = result * base;
        }
        return result;
    }
}