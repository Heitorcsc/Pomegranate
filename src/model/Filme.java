package model;


public class Filme {
    private String nome;
    private Double duracao;
    private String sinopse;
    private Double valor;

    public Filme(String nome, Double duracao, String sinopse, Double valor){
        this.nome = nome;
        this.duracao = duracao;
        this.sinopse = sinopse;
        this.valor = valor;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public double getDuracao(){
        return duracao;
    }

    public void setDuracao(double duracao){
        if(duracao > 0){
            this.duracao = duracao;
        } else{
            System.out.println("O filme não pode ter 0 minutos");
        }
        
    }
    public String getSinopse(){
        return sinopse;
    }

    public void setSinopse(String sinopse){
        this.sinopse = sinopse;
    }
    public double getValor(){
        return valor;
    }

    public void setValor(double valor){
        if (valor >= 0){
            this.valor = valor;
        }
        else{
            System.out.println("O valor não pode ser negativo");
        }
    }
    @Override
    public String toString(){
        return "Filme: " + nome +
        " | Duração: " + duracao + "min" +
        " | Valor: R$" + valor +
        " | Sinope: " + sinopse;
    }
}

