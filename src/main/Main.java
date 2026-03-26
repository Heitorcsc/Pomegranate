package main;

import model.*;
import service.*;

public class Main {
    public static void main(String[] args) {
        
        Filme filme = new Filme("Inception", 148.0, "Um ladrão que rouba segredos", 20.0);

        
        Sessao sessao = new Sessao(filme, "20:00 - 22:00");

        
        Sala sala = new Sala("Sala 1", 7);
        sala.adicionarSessao(0, sessao);

        
        Usuario usuario = new Usuario("heitor", "123.456.789-00", "senha123", 20, 'M',
                "heitor@email.com", "Heitor Silva", "1234567890123456", "123");

        
        Bilhete bilhete = new Bilhete(usuario, usuario.getCpf(), sala, sessao, filme, 0, "A5");

        CompraOnline compra = new CompraOnline(usuario);
        compra.comprarBilhetes(bilhete);
        compra.finalizarCompra("senha123");

        System.out.println(filme);
        System.out.println(usuario);
        System.out.println(sessao);
        System.out.println(sala);
        System.out.println(bilhete);
        System.out.println(compra);
    }
}