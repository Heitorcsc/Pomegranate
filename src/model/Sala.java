package model;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private String nome;
    private Sessao[] gradeSessoes; 

    public Sala(String nome, int tamanhoGrade) {
        this.nome = nome;
        this.gradeSessoes = new Sessao[tamanhoGrade];
    }

    public void adicionarSessao(int posicao, Sessao sessao) {
        if (posicao >= 0 && posicao < gradeSessoes.length) {
            this.gradeSessoes[posicao] = sessao;
        }
    }

    
    public List<Sessao> listarSessoesAtivas() {
        List<Sessao> ativas = new ArrayList<>();
        for (Sessao s : gradeSessoes) {
            if (s != null) {
                ativas.add(s);
            }
        }
        return ativas;
    }

    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Sessao[] getGradeSessoes() { return gradeSessoes; }
    public void setGradeSessoes(Sessao[] gradeSessoes) { this.gradeSessoes = gradeSessoes; }
    
    @Override
    public String toString(){
        return "Sala: " + nome +
        " | Sessões ativas: " + listarSessoesAtivas().size();
    }
}