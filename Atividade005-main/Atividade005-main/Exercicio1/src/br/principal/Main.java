package br.principal;

import br.modelos.Aluno;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno("Matheus", 7.5, 8.0, 6.5, 9.0); 

        System.out.println("--- Alunos ---");
        aluno1.imprimirInformacoes();
        aluno2.imprimirInformacoes();

        System.out.println("Média de " + aluno2.nome + ": " + aluno2.calcularMedia());
        System.out.println("Aprovado com nota mínima 6? " + aluno2.verificarNotaAprovacao(6));
        System.out.println();
    }
}