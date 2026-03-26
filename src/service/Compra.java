package service;

import model.Bilhete;
import model.Usuario;
import java.util.ArrayList;

public class Compra {
    private Usuario usuario;
    private ArrayList<Bilhete> bilhetes;
    private ArrayList<String> itens;
    private double valorTotal;

    public Compra(Usuario usuario) {
        this.usuario = usuario;
        this.bilhetes = new ArrayList<>();
        this.itens = new ArrayList<>();
        this.valorTotal = 0;
    }

    public void comprarBilhetes(Bilhete bilhete) {
        bilhete.calcularValor();
        bilhetes.add(bilhete);
        valorTotal += bilhete.getValor();
    }

    public void comprarBilhetes(ArrayList<Bilhete> novosBilhetes) {
        for (Bilhete bilhete : novosBilhetes) {
            bilhete.calcularValor();
            bilhetes.add(bilhete);
            valorTotal += bilhete.getValor();
        }
    }

    public void adicionarItem(String item) {
        itens.add(item);
    }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public ArrayList<Bilhete> getBilhetes() { return bilhetes; }
    public void setBilhetes(ArrayList<Bilhete> bilhetes) { this.bilhetes = bilhetes; }

    public ArrayList<String> getItens() { return itens; }
    public void setItens(ArrayList<String> itens) { this.itens = itens; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }

    public void finalizarCompra() {
    if (bilhetes.isEmpty()) {
        System.out.println("Nenhum bilhete adicionado à compra!");
        return;
    }
    System.out.println("Resumo da compra:");
    System.out.println(this.toString());
}

    @Override
    public String toString() {
        return "Compra | Usuário: " + usuario.getUser() +
               " | Bilhetes: " + bilhetes.size() +
               " | Itens: " + itens +
               " | Total: R$" + valorTotal;
    }
}