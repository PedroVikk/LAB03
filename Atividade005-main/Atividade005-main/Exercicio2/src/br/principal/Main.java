package br.principal;

import br.modelos.Turma;

public class Main {
    public static void main(String[] args){
       
        String[] listaAlunos = {"Matheus", "Ana", "Carlos", null, "Beatriz"};
        Turma turma = new Turma("Turma A", listaAlunos);

        System.out.println("--- Turma ---");
        turma.imprimirTurma();
        System.out.println("Quantidade de alunos cadastrados: " + turma.quantidadeAlunos());
        System.out.println("Aluno 'Carlos' na turma? " + turma.buscarAluno("Carlos"));
        System.out.println("Aluno 'Pedro' na turma? " + turma.buscarAluno("Pedro"));
        System.out.println();
    }

}