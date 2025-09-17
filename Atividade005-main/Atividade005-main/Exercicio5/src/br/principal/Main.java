package br.principal;

import br.modelos.Estoque;

public class Main {
    public static void main(String[] args) {
        Estoque estoque = new Estoque("Arroz", 10, 5, 0, 20, 15);

        System.out.println("--- Estoque ---");
        estoque.imprimirEstoque();
        System.out.println("Total em estoque: " + estoque.calcularTotalEstoque());
        System.out.println("Existe lote com mais de 12 itens? " + estoque.verificarDisponibilidade(12));
        System.out.println("Existe lote com mais de 25 itens? " + estoque.verificarDisponibilidade(25));
    }
}
