package org.example;

public class Pedreiro {
    // Padrão GRASP: Alta Coesão
    // A classe Pedreiro possui responsabilidade única e exclusiva: representar
    // um pedreiro e a tarefa que lhe é inerente (construir a casa).
    // Não há mistura de responsabilidades com outros profissionais,
    // o que garante alta coesão e torna a classe fácil de entender e manter.
    private String nome;
    public Pedreiro(String nome){
        this.nome = nome;
    }
    // executando somente o que compete a um pedreiro dentro do sistema.
    public void construirCasa(){
        System.out.println("Pedreiro "+nome+" construiu a casa.");
    }
}
