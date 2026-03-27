package model;

import service.Compra;

public class Estudante extends Usuario {

    public Estudante(String user, String cpf, String senha, int idade, char sexo,
                     String email, String nomeCartao, String numeroCartao, String codigoVerificadorCartao) {
        super(user, cpf, senha, idade, sexo, email, nomeCartao, numeroCartao, codigoVerificadorCartao);
    }

    // Sobrescreve realizarCompra para aplicar 50% de desconto em todos os bilhetes
    @Override
    public void realizarCompra(Compra compra) {
        compra.getBilhetes().forEach(bilhete -> {
            bilhete.setValor(bilhete.getValor() / 2);
        });
    }

    @Override
    public String toString() {
        return "[Estudante] " + super.toString();
    }
}