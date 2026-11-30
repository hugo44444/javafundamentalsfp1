package org.example;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.sum(2, 3));

        System.out.println(Calculator2.sum(2, 3));
        System.out.println(Calculator2.square(4));
        System.out.println(Calculator2.exponential(2, 5));
        System.out.println(Calculator2.PI);
    }
}