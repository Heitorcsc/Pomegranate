package model;

public interface GerenciaFilmes {
    void incluirFilme(Filme filme);
    void excluirFilme(String nome);
    void alterarFilme(Filme filme);
}