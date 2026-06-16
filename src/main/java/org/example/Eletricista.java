package org.example;

public class Eletricista {
    // Padrão GRASP: Alta Coesão
    // A classe Eletricista possui responsabilidade única e exclusiva: representar
    // um Eletricista e a tarefa que lhe é inerente (fazer a parte elétrica da casa).
    // Não há mistura de responsabilidades com outros profissionais,
    // o que garante alta coesão e torna a classe fácil de entender e manter.
    private String nome;
    public Eletricista(String nome){
        this.nome = nome;
    }
    // executando somente o que compete a um eletricista dentro do sistema.
    public void fazerParteEletrica(){
        System.out.println("Eletricista "+nome+" fez a parte eletrica da casa.");
    }
}
