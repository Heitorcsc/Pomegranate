package model;

public class Filme {

    private String nome;
    private double duracao;
    private String sinopse;
    private double valor;
    private double nota;
    private int quantidadeCriticos;
    private Critica[] criticas;

    private static final int MAX_CRITICAS = 100;

    public Filme(String nome, double duracao, String sinopse, double valor) {
        this.nome = nome;
        this.duracao = duracao;
        this.sinopse = sinopse;
        this.valor = valor;
        this.nota = 0.0;
        this.quantidadeCriticos = 0;
        this.criticas = new Critica[MAX_CRITICAS];
    }

    public void adicionarCritica(Critica critica) {
        for (int i = 0; i < criticas.length; i++) {
            if (criticas[i] == null) {
                criticas[i] = critica;
                return;
            }
        }
        System.out.println("Limite de críticas atingido.");
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getDuracao() { return duracao; }
    public void setDuracao(double duracao) {
        if (duracao > 0) {
            this.duracao = duracao;
        } else {
            System.out.println("O filme não pode ter 0 minutos.");
        }
    }

    public String getSinopse() { return sinopse; }
    public void setSinopse(String sinopse) { this.sinopse = sinopse; }

    public double getValor() { return valor; }
    public void setValor(double valor) {
        if (valor >= 0) {
            this.valor = valor;
        } else {
            System.out.println("O valor não pode ser negativo.");
        }
    }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    public int getQuantidadeCriticos() { return quantidadeCriticos; }
    public void setQuantidadeCriticos(int quantidadeCriticos) { this.quantidadeCriticos = quantidadeCriticos; }

    public Critica[] getCriticas() { return criticas; }

    @Override
    public String toString() {
        return "Filme: " + nome +
               " | Duração: " + duracao + " min" +
               " | Valor: R$" + valor +
               " | Nota: " + String.format("%.1f", nota) +
               " | Sinopse: " + sinopse;
    }
}