package com.compracerta.trainer.model;

public class ExercicioTeste {
    public static void main(String[] args) {

        Exercicio e1 = new Exercicio("Teste", 1, "Teste", 4, "Teste");

        System.out.println("Segue o tópico: " + e1.topico);
        System.out.println("Segue o exercício: " + e1.idExercicio);
        System.out.println("Segue o enunciado: " + e1.enunciado);
        System.out.println("Segue a dificuldade: " + e1.dificuldade);
        System.out.println("Segue a saída: " + e1.saida);
    }
}
