package model;

public class Bilhete {

    
    private Usuario user;
    private String cpf;
    private Sala sala;
    private Sessao sessao;
    private Filme filme;
    private double valor;
    private String cadeiraComprada;


    public Bilhete(Usuario user, String cpf, Sala sala, Sessao sessao, Filme filme, double valor, String cadeiraComprada) {
        this.user = user;
        this.cpf = cpf;
        this.sala = sala;
        this.sessao = sessao;
        this.filme = filme;
        this.valor = valor;
        this.cadeiraComprada = cadeiraComprada;
    }

    public Usuario getUser() {
    return user;
}

    public void setUser(Usuario user) {
        this.user = user;
}

    public  String getCpf(){
        return cpf;
    }
    public void setCpf(String cpf){
        this.cpf = cpf;
    }
    public Sala getSala() {
        return sala;
    }
    public void setSala(Sala sala){
        this.sala = sala;
    }
    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if(valor >= 0) {
            this.valor = valor;
        } else{
            System.out.println("O valor não pode ser negativo");
        }
    }

    public String getCadeiraComprada() {
        return cadeiraComprada;
    }

    public void setCadeiraComprada(String cadeiraComprada) {
        this.cadeiraComprada = cadeiraComprada;
    }

    public void calcularValor() {
    int idade = user.getIdade();
    if (idade < 18 || idade >= 60) {
        this.valor = filme.getValor() / 2;
    } else {
        this.valor = filme.getValor();
    }
}
    @Override
    public String toString(){
        return "Bilhete | Filme: " + filme.getNome() +
        " | Sala | " + sala.getNome() +
        " | Cadeira | " + cadeiraComprada +
        " | Valor | " + valor;
    }
}



