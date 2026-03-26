package service;

import model.Usuario;

public class CompraOnline extends Compra {

    public CompraOnline(Usuario usuario) {
        super(usuario);
    }
    public void finalizarCompra(String senhaDigitada){
        super.finalizarCompra();
        if (senhaDigitada.equals(getUsuario().getSenha())) {
            System.out.println("Compra finalizada com sucesso!");
        } else {
            System.out.println("Senha incorreta, compra não finalizada!");
        }
    }
}