package com.example;

public class Estudiante {

    private String nombre;
    private int edad;
    private double notaFinal;

    // Constructor
    public Estudiante(String nombre, int edad, double notaFinal) {
        this.nombre = nombre;
        this.edad = edad;
        this.notaFinal = notaFinal;
    }

    // Getter
    public String getNombre() {
        return nombre;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    // Metodo
    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " - Edad: " + edad + " - Nota: " + notaFinal);
    }
}