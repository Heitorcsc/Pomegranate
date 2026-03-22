package model;
import java.util.Scanner;

public class Filme {
    private String nome;
    private Double duracao;
    private String sinopse;
    private Double valor;

    Public Filme(String nome, Double duracao, String sinopse, Double valor){
        this.nome = nome;
        this.duracao = duracao;
        this.sinopse = sinopse;
        this.valor = valor;
    }

    Public string getNome(){
        return nome;
    }

    Public void setNome(String nome){
        this.nome = nome;
    }
    Public double getDuracao(){
        return duracao;
    }

    Public void setDuracao(double duracao){
        if(duracao > 0){
            this.duracao = duracao;
        } else{
            System.out.println("O filme não pode ter 0 minutos");
        }
        
    }
    Public string getSinopse(){
        return sinopse;
    }

    Public void setSinopse(String sinopse){
        this.sinopse = sinopse;
    }
     Public double getValor(){
        return valor;
    }

    Public void setValor(double valor){
        if (valor >= 0){
        this.valor = valor;
        } else{
            System.out.println("O valor não pode ser negativo");
        }

}
}