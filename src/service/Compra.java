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

    public ArrayList<Produtos> getItens() {
        return itens;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    private CupomPromocional cupom;

    public void aplicarCupom(CupomPromocional cupom) {
        this.cupom = cupom;
        this.valorTotal = valorTotal - (valorTotal * cupom.getDesconto());
    }
    
    public void finalizarCompra() {
    System.out.println("Compra finalizada | Total: R$" + String.format("%.2f", valorTotal));
    }
      
    public void adicionarBilhete(Bilhete bilhete, CupomPromocional cupom) {
        bilhetes.add(bilhete);
        double valor = bilhete.getValor() - (bilhete.getValor() * cupom.getDesconto());
        this.valorTotal += valor;
    }

    
    public void adicionarItem(Produtos item, CupomPromocional cupom) {
        itens.add(item);
        double valor = item.getValor() - (item.getValor() * cupom.getDesconto());
        this.valorTotal += valor;
    }

    @Override
    public String toString() {
        return "Compra | Usuario: " + usuario.getUser() +
               " | Bilhetes: " + bilhetes.size() +
               " | Itens: " + itens +
               " | Total: R$" + String.format("%.2f", valorTotal);
    }
}