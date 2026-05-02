package model;


public class Filme {
    private String nome;
    private Double duracao;
    private String sinopse;
    private Double valor;

    public Filme(String nome, Double duracao, String sinopse, Double valor){
        this.nome = nome;
    private String tituloDoFilme;
    private String duracao;
    private String sinopse;
    private float valor;

    public Filme(String tituloDoFilme,String duracao,String sinopse, float valor){
        this.tituloDoFilme = tituloDoFilme;
        this.duracao = duracao;
        this.sinopse = sinopse;
        this.valor = valor;
    }

<<<<<<< HEAD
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
=======
    public String getTituloDoFilme(){
        return tituloDoFilme;
    }
    public void setTituloDoFilme(String tituloDoFilme){
        this.tituloDoFilme=tituloDoFilme;
    }
    public String getDuracao() {
        return duracao;
    }
    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }
    public String getSinopse() {
        return sinopse;
    }
    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }
    public float getValor() {
        return valor;
    }
    public void setValor(float valor) {
        this.valor = valor;
    }
    
    

>>>>>>> feature/trabalhando-na-classe-filme
}

