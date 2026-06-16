package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Os padrões utilizados foram o de Criador (Creator) e o de Alta Coesão (High Cohesion).
        // Como primeiro exemplo, temos uma montadora de móveis, a qual é responsável pela criação do objeto "Moveis".
        // Como segundo exemplo, temos profissionais responsáveis por partes distintas de uma obra:
        // o pedreiro constrói a casa, o eletricista faz a parte elétrica e o marceneiro faz os móveis sob medida.
        Montadora m1 = new Montadora("brasil moveis da silva"); //instanciando a montadora de moveis
        Moveis mesa = m1.fazerMovel("carvalho", 8.8); //usando a intancia da montadora para fazer o móvel
        mesa.exibir(); //exibindo info do objeto criado

        Marceneiro marceneiro = new Marceneiro("Jorge");//instanciando o marceneiro
        Eletricista eletricista = new Eletricista("Maicom");//instanciando o eletricista
        Pedreiro pedreiro = new Pedreiro("Adelmir");//instanciando o pedreiro

        pedreiro.construirCasa();//o que o pedreiro faz
        eletricista.fazerParteEletrica();//o que o eletricista faz
        marceneiro.fazerMoveisPlanejados();// o que o marceneiro faz
    }
}