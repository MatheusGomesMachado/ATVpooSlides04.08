package Exercicio2;

public class Aluno {

    private String nome;
    private double nota;


    public Aluno(String nome) {
        this.nome = nome;
        this.nota = 0.0;
    }


    public void adicionarNota(double valor) {
        if (valor > 0 && (this.nota + valor) <= 10) {
            this.nota += valor;
            System.out.println("Nota adicionada com sucesso!");
        } else {
            System.out.println("Valor inválido para adicionar. A nota não pode ultrapassar 10 e deve ser positiva.");
        }
    }


    public void retirarNota(double valor) {
        if (valor > 0 && this.nota >= valor) {
            this.nota -= valor;
            System.out.println("Nota retirada com sucesso!");
        } else {
            System.out.println("Valor inválido para retirada. Não há nota suficiente ou valor negativo.");
        }
    }


    public double consultarNota() {
        return this.nota;
    }


    public String getNome() {
        return this.nome;
    }


    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("João");

        System.out.println("Aluno: " + aluno1.getNome());
        System.out.println("Nota inicial: " + aluno1.consultarNota());

        aluno1.adicionarNota(5);  
        aluno1.adicionarNota(6);   
        aluno1.retirarNota(2);    
        aluno1.retirarNota(10);   

        System.out.println("Nota final: " + aluno1.consultarNota());
    }
}
