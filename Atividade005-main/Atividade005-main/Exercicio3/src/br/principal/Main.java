package br.principal;

import br.modelos.Biblioteca;

public class Main {
    public static void main(String[] args){
        String[] livros = {"Java Básico", "Algoritmos", "Estrutura de Dados", null, "Banco de Dados"};
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", livros);

        System.out.println("--- Biblioteca ---");
        biblioteca.imprimirLivros();
        System.out.println("Livros disponíveis: " + biblioteca.contarLivrosDisponiveis());
        System.out.println("Livro 'Java Básico' disponível? " + biblioteca.verificarDisponibilidade("Java Básico"));
        System.out.println("Livro 'Python Avançado' disponível? " + biblioteca.verificarDisponibilidade("Python Avançado"));
        System.out.println();


    }
}