package org.example;

public class Moveis {
    //informações sobre o objeto móveis.
    private String madeira;
    private Double tamanho;

    public Moveis(String madeira,Double tamanho){
        this.madeira=madeira;
        this.tamanho=tamanho;
    }
    public void exibir(){
        System.out.println("madeira usada: "+madeira);
        System.out.println("tamanho em metros quadrados: "+tamanho);
    }
}
