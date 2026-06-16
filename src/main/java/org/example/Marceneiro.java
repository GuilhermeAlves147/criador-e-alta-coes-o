package org.example;
public class Marceneiro {
    // Padrão GRASP: Alta Coesão
    // A classe Marceneiro possui responsabilidade única e exclusiva: representar
    // um Marceneiro e a tarefa que lhe é inerente (fazer móveis sob medida para a casa).
    // Não há mistura de responsabilidades com outros profissionais,
    // o que garante alta coesão e torna a classe fácil de entender e manter.
    //atributos e construtor
    private String nome;

    public Marceneiro(String nome){
        this.nome = nome;
    }
    public void fazerMoveisPlanejados(){
        // executando somente o que compete a um marceneiro dentro do sistema.
        System.out.println("Marceneiro "+nome+" fez os moveis planejados.");
    }
}