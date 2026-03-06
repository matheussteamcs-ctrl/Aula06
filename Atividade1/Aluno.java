package Atividade1;

public class Aluno {
    private String nome;
    private double nota;


    public void adicionarNota(double numero){
        if (numero > 0 && numero <= 10) {
            nota = numero;
        } else {
            System.out.println("A nota precisa ser igual ou menor que dez e ser positiva. ");
        }
    }

    public void retirarNota(double numero) {
        if(numero > 0 && numero <= nota) {
            nota -= numero;
        }else{
            System.out.println("Não foi possivel retirar está nota. ");
        }
    }

    public double getNota(){
        return nota;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
