package model;
import exception.CadeiraOculpadaException;

public class Sessao {
    private Filme filme;
    private String horario;
    private boolean[][] cadeiras;

    private static final int LINHAS = 10;
    private static final int COLUNAS = 15;

    public Sessao(Filme filme, String horario) {
        this.filme = filme;
        this.horario = horario;
        this.cadeiras = new boolean[LINHAS][COLUNAS];
        inicializarCadeiras();
    }

    private void inicializarCadeiras() {
        for (int i = 0; i < LINHAS; i++) {
            for (int j = 0; j < COLUNAS; j++) {
                cadeiras[i][j] = true;
            }
        }
    }

    public boolean reservarCadeira(int linha, int coluna) throws CadeiraOculpadaException {
    if (cadeiras[linha][coluna]) {
        cadeiras[linha][coluna] = false;
        return true;
    } else {
        throw new CadeiraOculpadaException("Cadeira já ocupada!");
    }
}

    public Filme getFilme() {
        return filme;
    }
    public void setFilme(Filme filme){
        this.filme = filme;
    }

    public String getHorario() {
        return horario;
    }
    public void setHorario(String horario) {
        this.horario = horario;
    }

    public boolean[][] getCadeiras() {
        return cadeiras;
    }
    public void setCadeiras(boolean[][] cadeiras) {
        this.cadeiras = cadeiras;
    }

    @Override
    public String toString() {
        return "Sessão | Filme: " + filme.getNome() +
                " | Horário: " + horario;
    }
}