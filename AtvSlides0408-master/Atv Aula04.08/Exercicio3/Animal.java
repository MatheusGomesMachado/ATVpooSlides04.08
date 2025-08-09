package Exercicio3;

public class Animal {
   
    private String nome;
    private String especie;
   
    public Animal(String nome, String especie) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do animal não pode ser vazio.");
        }
        this.nome = nome;
        this.especie = especie;
    }

  
    public String consultarInfo() {
        return "Nome: " + this.nome + ", Espécie: " + this.especie;
    }

    public void mudarNome(String novoNome) {
        if (novoNome != null && !novoNome.trim().isEmpty()) {
            this.nome = novoNome;
            System.out.println("Nome alterado com sucesso!");
        } else {
            System.out.println("O nome não pode ser vazio ou nulo.");
        }
    }

   
    public static void main(String[] args) {
        Animal pet = new Animal("Rex", "Cachorro");
 
        System.out.println(pet.consultarInfo());

        pet.mudarNome("Bolt");
        System.out.println(pet.consultarInfo());

        pet.mudarNome("");
        System.out.println(pet.consultarInfo());
    }
}
