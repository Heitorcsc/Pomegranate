package model;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private String nome;
    private Sessao[] gradeSessoes; // Grade de tamanho fixo

    public Sala(String nome, int tamanhoGrade) {
        this.nome = nome;
        this.gradeSessoes = new Sessao[tamanhoGrade];
    }

    // Método para registrar sessão (pode ser nula conforme o requisito)
    public void adicionarSessao(int posicao, Sessao sessao) {
        if (posicao >= 0 && posicao < gradeSessoes.length) {
            this.gradeSessoes[posicao] = sessao;
        }
    }

    // Regra: "Caso não exista sessão... não irá aparecer para o usuário"
    public List<Sessao> listarSessoesAtivas() {
        List<Sessao> ativas = new ArrayList<>();
        for (Sessao s : gradeSessoes) {
            if (s != null) {
                ativas.add(s);
            }
        }
        return ativas;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Sessao[] getGradeSessoes() { return gradeSessoes; }
    public void setGradeSessoes(Sessao[] gradeSessoes) { this.gradeSessoes = gradeSessoes; }
}