package service;

import enums.CupomPromocional;
import enums.Produtos;
import java.util.ArrayList;
import model.Bilhete;
import model.Usuario;

public class Compra {

    private Usuario usuario;
    private ArrayList<Bilhete> bilhetes = new ArrayList<>();
    private ArrayList<Produtos> itens = new ArrayList<>();
    private double valorTotal;
    private CupomPromocional cupom;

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

    public void aplicarCupom(CupomPromocional cupom) {
        if (this.cupom != null) {
            System.out.println("Cupom já aplicado!");
            return;
        }
        this.cupom = cupom;
        this.valorTotal = valorTotal - (valorTotal * cupom.getDesconto());
    }

    public void finalizarCompra() {
        System.out.println("Compra finalizada | Total: R$" + String.format("%.2f", valorTotal));
    }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public ArrayList<Bilhete> getBilhetes() { return bilhetes; }
    public ArrayList<Produtos> getItens() { return itens; }
    public double getValorTotal() { return valorTotal; }
    public CupomPromocional getCupom() { return cupom; }

    @Override
    public String toString() {
        return "Compra | Usuario: " + usuario.getUser() +
               " | Bilhetes: " + bilhetes.size() +
               " | Itens: " + itens +
               " | Total: R$" + String.format("%.2f", valorTotal);
    }
}