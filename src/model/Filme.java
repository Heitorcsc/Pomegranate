package model;

import enums.Salas;
import exception.VendasException;

public class Bilhete {

    private Usuario user;
    private String cpf;
    private Sala sala;
    private Sessao sessao;
    private Filme filme;
    private Salas tipoSala;
    private double valor;
    private String cadeiraComprada;

    public Bilhete(Usuario user, String cpf, Sala sala, Sessao sessao, Filme filme, Salas tipoSala, String cadeiraComprada) throws VendasException {
        if (cpf.length() != 11) {
            throw new IllegalArgumentException("O CPF deve ter 11 dígitos!");
        }

        // ✅ Erro 3 — filme não está em cartaz
        if (!filme.isEmCartaz()) {
            throw new VendasException(VendasException.FILME_NAO_CARTAZ);
        }

        // ✅ Erro 1 — horário já passou (compara string "HH:mm" lexicograficamente)
        String agora = String.format("%02d:%02d",
            java.time.LocalTime.now().getHour(),
            java.time.LocalTime.now().getMinute());
        if (sessao.getHorario().compareTo(agora) < 0) {
            throw new VendasException(VendasException.PASSOU_DA_HORA);
        }

        this.user = user;
        this.cpf = cpf;
        this.sala = sala;
        this.sessao = sessao;
        this.filme = filme;
        this.tipoSala = tipoSala;
        this.cadeiraComprada = cadeiraComprada;
        this.valor = filme.getValor() * tipoSala.getMultiplicador();
    }

    public Usuario getUser() { return user; }
    public void setUser(Usuario user) { this.user = user; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public Sala getSala() { return sala; }
    public void setSala(Sala sala) { this.sala = sala; }

    public Sessao getSessao() { return sessao; }
    public void setSessao(Sessao sessao) { this.sessao = sessao; }

    public Filme getFilme() { return filme; }
    public void setFilme(Filme filme) { this.filme = filme; }

    public Salas getTipoSala() { return tipoSala; }
    public void setTipoSala(Salas tipoSala) { this.tipoSala = tipoSala; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public String getCadeiraComprada() { return cadeiraComprada; }
    public void setCadeiraComprada(String cadeiraComprada) { this.cadeiraComprada = cadeiraComprada; }

    @Override
    public String toString() {
        return "Bilhete | Filme: " + filme.getNome() +
               " | Sala: " + sala.getNome() +
               " | Tipo: " + tipoSala.getTipo() +
               " | Cadeira: " + cadeiraComprada +
               " | Valor: R$" + String.format("%.2f", valor);
    }
}