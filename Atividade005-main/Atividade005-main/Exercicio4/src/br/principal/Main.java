package br.principal;

import br.modelos.Empresa;

public class Main {
    public static void main(String[] args){
        String[] funcionarios = {"Lucas", "Fernanda", "João", null, "Mariana"};
        Empresa empresa = new Empresa("Tech Solutions", funcionarios);

        System.out.println("--- Empresa ---");
        empresa.imprimirFuncionarios();
        System.out.println("Número de funcionários: " + empresa.contarFuncionarios());
        System.out.println("Funcionário 'João' cadastrado? " + empresa.verificarFuncionario("João"));
        System.out.println("Funcionário 'Pedro' cadastrado? " + empresa.verificarFuncionario("Pedro"));
        System.out.println();


    }
}