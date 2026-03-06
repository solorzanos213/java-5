package com.example;

public class Main {

    public static void main(String[] args) {

        // Libro
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel Garcia Marquez", 417);
        libro1.mostrarInfo();

        // Cuenta bancaria
        CuentaBancaria cuenta = new CuentaBancaria("Sofia", 1000);
        cuenta.depositar(500);
        cuenta.retirar(200);
        cuenta.mostrarSaldo();

        // Estudiante
        Estudiante estudiante = new Estudiante("Sofia", 20, 4.5);
        estudiante.mostrarInfo();
    }
}