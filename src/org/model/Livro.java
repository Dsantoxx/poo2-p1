package org.model;

public class Livro {
    public String titulo;
    private String autor;
    protected double preco;
    int paginas;                // default (package-private)

    public Livro() {
        this.titulo = "Até o ultimo homem";
        this.autor = "Monteiro Lobato";
        this.preco = 200.00;
        this.paginas = 300;
    }

    public void detalhesDoLivro() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Páginas: " + paginas);
    }
}