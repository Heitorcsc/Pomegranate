package model;

public class Filme {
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
    
    

}
