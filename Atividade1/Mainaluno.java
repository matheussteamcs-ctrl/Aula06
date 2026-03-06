package Atividade1;

public class Mainaluno {
    public static void main (String[] args) {
        Aluno aluno1 = new Aluno();

        aluno1.setNome("Matheus");

        aluno1.adicionarNota(10);

        System.out.println("Nota atual: " + aluno1.getNota());
        System.out.println("Nome do aluno: "+ aluno1.getNome());

        aluno1.retirarNota(3);

        System.out.println("Nota após retirar: " + aluno1.getNota());
    }
}
