package tn.fss.calculatrice.metier;

/**
 * Classe metier : contient la logique des quatre operations.
 * Elle est independante de REST (separation des responsabilites).
 */
public class Calculatrice {

    public double addition(double a, double b) {
        return a + b;
    }

    public double soustraction(double a, double b) {
        return a - b;
    }

    public double multiplication(double a, double b) {
        return a * b;
    }

    public double division(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division par zero impossible");
        }
        return a / b;
    }
}
