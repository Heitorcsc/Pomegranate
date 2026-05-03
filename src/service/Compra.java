package service;

import java.util.ArrayList;
import enums.CupomPromocional;
import enums.Produtos;
import model.Bilhete;
import model.Usuario;
public class Compra {

    private Usuario usuario;
    private ArrayList<Bilhete> bilhetes = new ArrayList<>();
    private ArrayList<Produtos> itens = new ArrayList<>();
    private double valorTotal;

    public Compra(Usuario usuario) {
        this.usuario = usuario;
        this.valorTotal = 0;
    }

    public void adicionarBilhete(Bilhete bilhete) {
        bilhetes.add(bilhete);
        this.valorTotal += bilhete.getValor();
    }

    public void adicionarItem(Produtos item) {
    itens.add(item);
    this.valorTotal += item.getValor();
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public ArrayList<Bilhete> getBilhetes() {
        return bilhetes;
    }

    public ArrayList<String> getItens() {
        return itens;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    @Override
    public String toString() {
        return "Compra | Usuario: " + usuario.getUser() +
               " | Bilhetes: " + bilhetes.size() +
               " | Itens: " + itens +
               " | Total: R$" + String.format("%.2f", valorTotal);
    }
}