package org.example;

public class Montadora {
    // Padrão GRASP:Criador
    // Montadora é responsável por criar objetos do tipo Moveis porque:
    // - Ela tem os dados necessários para construir um Movel
    // - Ela é especialista no domínio de fabricação de móveis
    // Isso atende ao Criador pois delegamos a criação ao objeto que tem
    // mais contexto e responsabilidade sobre o que está sendo criado.
    private String nome;
    public Montadora(String nome){
        this.nome=nome;
    }
    // Creator aplicado aqui: este metodo instancia e retorna o objeto Moveis
    // centralizando a lógica de criação nesta classe especialista.
    public Moveis fazerMovel(String madeira, Double tamanho) {
        System.out.println(this.nome + " fabricou um móvel.");
        return new Moveis(madeira, tamanho);
    }
}
