package Exercicio1;

public class Livro {
    private String titulo;
    private String autor;
    private int ano;

    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public int getAno() {
        return ano;
    }
     public void getTitulo(String titulo) {
        this.titulo = titulo;
     }
     public void getAutor(String autor) {
        this.autor = autor;
     }
     public String getAno(int ano) {
        if (ano <= 1500) {
            return "Ano invalido";
        }
        this.ano = 2025;
        return "Ano correto";
     }
}
