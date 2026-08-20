package com.compracerta.trainer.model;

public class Exercicio {

    String topico;
    int idExercicio;
    String enunciado;
    int dificuldade;
    String saida;

    public Exercicio (String topico,  int idExercicio, String enunciado, int dificuldade, String saida) {

        this.topico = topico;
        this.idExercicio = idExercicio;
        this.enunciado = enunciado;
        this.dificuldade = dificuldade;
        this.saida = saida;
    }
}
