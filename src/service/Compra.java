package service;

import enums.CupomPromocional;
import enums.Produtos;
import java.util.ArrayList;
import model.Bilhete;
import model.Usuario;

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

    // --- Compra de bilhetes ---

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

    // Sobrecarga com cupom — bilhete único
    public void comprarBilhetes(Bilhete bilhete, CupomPromocional cupom) {
        bilhete.calcularValor();
        double desconto = bilhete.getValor() * cupom.getDesconto();
        bilhete.setValor(bilhete.getValor() - desconto);
        bilhetes.add(bilhete);
        valorTotal += bilhete.getValor();
        System.out.println("Cupom " + cupom.getNome() + " aplicado! Desconto: R$" + String.format("%.2f", desconto));
    }

    // Sobrecarga com cupom — lista de bilhetes
    public void comprarBilhetes(ArrayList<Bilhete> novosBilhetes, CupomPromocional cupom) {
        for (Bilhete bilhete : novosBilhetes) {
            bilhete.calcularValor();
            double desconto = bilhete.getValor() * cupom.getDesconto();
            bilhete.setValor(bilhete.getValor() - desconto);
            bilhetes.add(bilhete);
            valorTotal += bilhete.getValor();
        }
        System.out.println("Cupom " + cupom.getNome() + " aplicado em " + novosBilhetes.size() + " bilhete(s).");
    }

    // --- Adição de itens ---

    public void adicionarItem(Produtos produto) {
        itens.add(produto.getNome());
        valorTotal += produto.getValor();
    }

    // Sobrecarga com cupom
    public void adicionarItem(Produtos produto, CupomPromocional cupom) {
        double valorComDesconto = produto.getValor() * (1 - cupom.getDesconto());
        itens.add(produto.getNome());
        valorTotal += valorComDesconto;
        System.out.println("Cupom " + cupom.getNome() + " aplicado em " + produto.getNome() +
                           "! Valor: R$" + String.format("%.2f", valorComDesconto));
    }

    // --- Finalizar ---

    public void finalizarCompra() {
        if (bilhetes.isEmpty()) {
            System.out.println("Nenhum bilhete adicionado à compra!");
            return;
        }
        System.out.println("Resumo da compra:");
        System.out.println(this);
    }

    // --- Getters e Setters ---

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public ArrayList<Bilhete> getBilhetes() { return bilhetes; }
    public void setBilhetes(ArrayList<Bilhete> bilhetes) { this.bilhetes = bilhetes; }

    public ArrayList<String> getItens() { return itens; }
    public void setItens(ArrayList<String> itens) { this.itens = itens; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }

    @Override
    public String toString() {
        return "Compra | Usuário: " + usuario.getUser() +
               " | Bilhetes: " + bilhetes.size() +
               " | Itens: " + itens +
               " | Total: R$" + String.format("%.2f", valorTotal);
    }
}