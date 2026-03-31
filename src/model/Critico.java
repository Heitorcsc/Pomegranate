package model;

import service.Compra;

public class Critico extends Usuario {

    private String origem;

    public Critico(String user, String cpf, String senha, int idade, char sexo,
                   String email, String nomeCartao, String numeroCartao, String codigoVerificadorCartao,
                   String origem) {
        super(user, cpf, senha, idade, sexo, email, nomeCartao, numeroCartao, codigoVerificadorCartao);
        this.origem = origem;
    }

    // Sobrescreve realizarCompra para zerar o valor de todos os bilhetes
    @Override
    public void realizarCompra(Compra compra) {
        compra.getBilhetes().forEach(bilhete -> bilhete.setValor(0));
    }

    // Atribui uma nota ao filme e recalcula a média
    public void atribuirNota(double nota, Filme filme) {
        if (nota < 0 || nota > 10) {
            System.out.println("Nota inválida! Deve ser entre 0 e 10.");
            return;
        }
        double totalAtual = filme.getNota() * filme.getQuantidadeCriticos();
        filme.setQuantidadeCriticos(filme.getQuantidadeCriticos() + 1);
        filme.setNota((totalAtual + nota) / filme.getQuantidadeCriticos());
    }

    // Insere uma crítica no vetor de críticas do filme
    public void atribuirCritica(String mensagem, Filme filme) {
        Critica novaCritica = new Critica(getUser(), this.origem, mensagem);
        filme.adicionarCritica(novaCritica);
    }

    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }

    @Override
    public String toString() {
        return "[Crítico] " + super.toString() + " | Origem: " + origem;
    }
}