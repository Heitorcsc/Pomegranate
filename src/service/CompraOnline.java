package service;
import model.Usuario;
import exception.VendasException;

public class CompraOnline extends Compra {

    public CompraOnline(Usuario usuario) {
        super(usuario);
    }

    // Adicionamos o "throws VendasException" na assinatura do método
    public void finalizarCompra(String senhaDigitada) throws VendasException {
        if (senhaDigitada.equals(getUsuario().getSenha())) {
            super.finalizarCompra();
            System.out.println("Compra finalizada com sucesso!");
        } else {
            // Em vez de só printar, a gente FORÇA o Java a parar o fluxo aqui!
            throw new VendasException("Senha incorreta! A compra não pôde ser finalizada.");
        }
    }
}