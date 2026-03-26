package service;

import model.Usuario;

public class CompraPresencial extends Compra {

    public CompraPresencial(Usuario usuario) {
        super(usuario);
    }

    @Override
    public void finalizarCompra() {
        super.finalizarCompra();
        System.out.println("Compra realizada com sucesso");
    }

    
    public void finalizarCompra(String numeroCartao, String codigoVerificador) {
        super.finalizarCompra();
        if(numeroCartao.equals(getUsuario().getNumeroCartao()) && codigoVerificador.equals(getUsuario().getCodigoVerificadorCartao())){
            System.out.println("Compra realizada com sucesso");
        } else{
            System.out.println("Operação negada");
        }
    }
}