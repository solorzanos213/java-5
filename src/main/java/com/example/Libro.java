package com.example;

public class Libro {

    private String titulo;
    private String autor;
    private int paginas;

    // Constructor
    public Libro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    // Getter
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getPaginas() {
        return paginas;
    }

    // Setter
    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    // Metodo
    public void mostrarInfo() {
        System.out.println("Libro: " + titulo + " - Autor: " + autor + " - Paginas: " + paginas);
    }
}