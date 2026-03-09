package model;

public class Sessao {
    private String filme;
    private String horario;
    private double valor;
    private boolean[][] cadeiras; // Representa as cadeiras disponíveis para compra

    // Dimensões fixas conforme o requisito de 15 colunas e 10 linhas
    private static final int LINHAS = 10;
    private static final int COLUNAS = 15;

    public Sessao(String filme, String horario) {
        this.filme = filme;
        this.horario = horario;
        this.valor = 20.00; // Valor de exemplo da tabela
        this.cadeiras = new boolean[LINHAS][COLUNAS];
        inicializarCadeiras();
    }

    private void inicializarCadeiras() {
        for (int i = 0; i < LINHAS; i++) {
            for (int j = 0; j < COLUNAS; j++) {
                this.cadeiras[i][j] = true; // true indica que a cadeira está livre
            }
        }
    }

    // Getters e Setters
    public String getFilme() { return filme; }
    public void setFilme(String filme) { this.filme = filme; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public boolean[][] getCadeiras() { return cadeiras; }
}