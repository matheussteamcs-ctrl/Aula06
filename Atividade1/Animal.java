package Atividade1;

public class Animal {
    private String nome;
    private String especie;

    public void consultarAnimal() {
        System.out.println("Nome: " + nome);
        System.out.println("Espécie: " + especie);
    }

    public void mudarNome(String nomeNovo) {
        if (nomeNovo != null && !nomeNovo.isEmpty()) {
            nome = nomeNovo;
        }else{
            System.out.println("Nome inválido.");
        }
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }
}
