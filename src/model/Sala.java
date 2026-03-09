package model;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private String nome;
    private Sessao[] gradeSessoes; // Lista de tamanho fixo para compor a grade

    public Sala(String nome, int tamanhoGrade) {
        this.nome = nome;
        this.gradeSessoes = new Sessao[tamanhoGrade]; // Inicializa com o tamanho da grade
    }

    /**
     * Adiciona uma sessão em um horário específico.
     * Se não for adicionada, a sessão permanece nula na grade.
     */
    public void adicionarSessao(int posicao, Sessao sessao) {
        if (posicao >= 0 && posicao < gradeSessoes.length) {
            this.gradeSessoes[posicao] = sessao;
        }
    }

    /**
     * Retorna a lista de sessões ignorando os horários vazios (nulos),
     * garantindo que não apareçam para o usuário.
     */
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
}