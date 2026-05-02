package main;

import enums.*;
import model.*;
import service.*;

public class Main {
    public static void main(String[] args) {

        // --- Criação do filme ---
        Filme filme = new Filme("Inception", 148.0, "Um ladrão que rouba segredos", 20.0);

        // --- Criação da sessão e sala ---
        Sessao sessao = new Sessao(filme, "20:00 - 22:00");
        Sala sala = new Sala("Sala 1", 7);
        sala.adicionarSessao(0, sessao);

        // --- Criação dos usuários ---
        Usuario usuario = new Usuario("heitor", "123.456.789-00", "senha123", 20, 'M',
                "heitor@email.com", "Heitor Silva", "1234567890123456", "123");

        Estudante estudante = new Estudante("maria", "987.654.321-00", "senha456", 22, 'F',
                "maria@email.com", "Maria Santos", "6543210987654321", "456");

        Critico critico = new Critico("joao", "111.222.333-44", "senha789", 35, 'M',
                "joao@email.com", "João Lima", "1111222233334444", "789", "CinemaScope");

        // --- Compra normal com multiplicador de sala ---
        System.out.println("=== Compra Normal (Sala 3D) ===");
        Bilhete bilhete1 = new Bilhete(usuario, usuario.getCpf(), sala, sessao, filme, Salas.SALA_3D, "A5");
        CompraOnline compra1 = new CompraOnline(usuario);
        compra1.comprarBilhetes(bilhete1);
        compra1.finalizarCompra("senha123");
        System.out.println(bilhete1);

    
        System.out.println("\n=== Compra com Cupom (Sala XD) ===");
        Bilhete bilhete2 = new Bilhete(estudante, estudante.getCpf(), sala, sessao, filme, Salas.SALA_XD, "B3");
        CompraOnline compra2 = new CompraOnline(estudante);
        compra2.comprarBilhetes(bilhete2, CupomPromocional.DESCONTO20);
        compra2.adicionarItem(Produtos.PIPOCA_GRANDE);
        compra2.adicionarItem(Produtos.REFRIGERANTE, CupomPromocional.DESCONTO10);
        compra2.finalizarCompra("senha456");
        System.out.println(bilhete2);

      
        System.out.println("\n=== Entrada de Crítico (grátis) ===");
        Bilhete bilheteCritico = new Bilhete(critico, critico.getCpf(), sala, sessao, filme, Salas.COMUM, "C1");
        CompraPresencial compraCritico = new CompraPresencial(critico);
        compraCritico.comprarBilhetes(bilheteCritico);
        critico.realizarCompra(compraCritico);  // zera o valor
        compraCritico.finalizarCompra();
        System.out.println(bilheteCritico);

        critico.atribuirNota(8.5, filme);
        critico.atribuirCritica("Roteiro brilhante, efeitos visuais impressionantes.", filme);
        System.out.println("\n=== Avaliação do Filme ===");
        System.out.println(filme);

   
        System.out.println("\n=== Objetos ===");
        System.out.println(sala);
        System.out.println(sessao);
        System.out.println(usuario);
        System.out.println(estudante);
        System.out.println(critico);
    }
}