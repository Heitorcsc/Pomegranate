package model;

public class Bilhete {

    private Usuario user;
    private String cpf;
    private Sala sala;
    private Sessao sessao;
    private Filme filme;
    private double valor;
    private String cadeiraComprada;
    private Sala tipoSala;

    public Bilhete(Usuario user, String cpf, Sala sala, Sessao sessao, Filme filme,  String cadeiraComprada) {
        this.user = user;
        this.cpf = cpf;
        this.sala = sala;
        this.sessao = sessao;
        this.filme = filme;
        //this.tipoSala = tipoSala;
        this.cadeiraComprada = cadeiraComprada;
        this.valor = calcularValor();
    }

    // Calcula o valor baseado na idade do usuário e no multiplicador da sala
    /*public void calcularValor() {
        double valorBase = filme.getValor();
        int idade = user.getIdade();

        // Meia-entrada: menores de 18 ou maiores de 60
        if (idade < 18 || idade >= 60) {
            valorBase = valorBase / 2;
        }

        // Aplica o multiplicador do tipo de sala
        this.valor = valorBase * tipoSala.getMultiplicador();
    }*/



    

    public Usuario getUser() {
        return user;
    }

    public void setUser(Usuario user) {
        this.user = user;
    }

    public String getCpf() {
        if (cpf.length()!=11) {
            throw new IllegalArgumentException(" o CPF deve ter 11 digitos!");
        }
        else{
            return cpf;

        }
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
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
        if (valor>0){
            throw new IllegalArgumentException("o valor deve ser maior que 0!");
        }
        else{
        return valor;
    }
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
     public String getCadeiraComprada() {
        return cadeiraComprada;
    }

    public void setCadeiraComprada(String cadeiraComprada) {
        this.cadeiraComprada = cadeiraComprada;
    }
     public Sala getTipoSala() {
        return tipoSala;
    }

    public void setTipoSala(Sala tipoSala) {
        this.tipoSala = tipoSala;
    }

    

 

    

     

    @Override
    public String toString() {
        return "Bilhete | Filme: " + filme.getNome() +
               " | Sala: " + sala.getNome() +
               //" | Tipo: " + tipoSala.getTipo() +
               " | Cadeira: " + cadeiraComprada +
               " | Valor: R$" + String.format("%.2f", valor);
    }

   

   
}