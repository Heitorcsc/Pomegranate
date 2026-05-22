package main;

import enums.*;
import exception.VendasException;
import model.*;
import service.*;

public class Main {
    public static void main(String[] args) {

        Filme filme = new Filme("Inception", 148.0, "Inception é um filme estadunidense de 2010, dos gêneros ficção científica e ação, escrito, dirigido e produzido por Christopher Nolan. É estrelado por Leonardo DiCaprio, Elliot Page e Joseph Gordon-Levitt, além de Marion Cotillard, Ken Watanabe, Tom Hardy, Cillian Murphy, Dileep Rao, Tom Berenger e Michael Caine. DiCaprio faz o papel de Dom Cobb, um ladrão especializado em extrair informações do inconsciente dos seus alvos durante o sonho. Incapaz de visitar seus filhos, Cobb tem a chance de vê-los em troca de um último trabalho: fazer a inserção, plantar a origem de uma ideia na mente de um rival de seu cliente. fonte: Warner Bros", 20.0);

        Sessao sessao = new Sessao(filme, "20:00");
        Sala sala = new Sala("Sala 1", 7);
        sala.adicionarSessao(0, sessao);

        Usuario usuario = new Usuario("heitor", "12345678900", "senha123", 20, 'M',
                "heitor@email.com", "Heitor Silva", "1234567890123456", "123");

        Estudante estudante = new Estudante("maria", "98765432100", "senha456", 22, 'F',
                "maria@email.com", "Maria Julia", "6543210987654321", "456");

        Critico critico = new Critico("joao", "11122233344", "senha789", 35, 'M',
                "guilherme@email.com", "Guilherme", "1111222233334444", "789", "CinemaAvaliações");

        try {
            System.out.println("=== Compra Normal (Sala 3D) ===");
            Bilhete bilhete1 = new Bilhete(usuario, usuario.getCpf(), sala, sessao, filme, Salas.SALA_3D, "A5");
            CompraOnline compra1 = new CompraOnline(usuario);
            compra1.adicionarBilhete(bilhete1);
            compra1.finalizarCompra("senha123");
            System.out.println(bilhete1);

            System.out.println("\n=== Compra Estudante com Cupom (Sala XD) ===");
            Bilhete bilhete2 = new Bilhete(estudante, estudante.getCpf(), sala, sessao, filme, Salas.SALA_XD, "B3");
            CompraOnline compra2 = new CompraOnline(estudante);
            compra2.adicionarBilhete(bilhete2);
            compra2.adicionarItem(Produtos.PIPOCA_GRANDE);
            compra2.adicionarItem(Produtos.REFRIGERANTE);
            compra2.aplicarCupom(CupomPromocional.DESCONTO20);
            compra2.finalizarCompra("senha456"); // ✅ senha correta do estudante
            System.out.println(bilhete2);

            System.out.println("\n=== Entrada de Crítico (grátis) ===");
            Bilhete bilheteCritico = new Bilhete(critico, critico.getCpf(), sala, sessao, filme, Salas.COMUM, "C1");
            CompraPresencial compraCritico = new CompraPresencial(critico);
            compraCritico.adicionarBilhete(bilheteCritico);
            critico.realizarCompra(compraCritico);
            compraCritico.finalizarCompra();
            System.out.println(bilheteCritico);

        } 
        catch (VendasException e) {
            System.out.println("Erro na compra: " + e.getMessage());
        }

        critico.atribuirNota(8.5, filme);
        critico.atribuirCritica("Roteiro brilhante, efeitos visuais impressionantes.", filme);
        System.out.println("\n=== Avaliação do Filme ===");
        System.out.println(filme);

        System.out.println("\n=== Catálogo de Filmes (Singleton) ===");
        Administrador admin = new Administrador("Admin", 40, "admin@email.com", 1200.0, 1);
        Funcionario func = new Funcionario("Func", 30, "func@email.com", 1000.0);

        admin.incluirFilme(filme);
        admin.incluirFilme(new Filme("Interstellar", 169.0, "O filme se passa em um futuro próximo, quando a Terra enfrenta graves problemas ambientais, como tempestades de poeira, pragas e escassez de alimentos, ameaçando a sobrevivência da espécie humana. Cooper (Matthew McConaughey), um ex-piloto e engenheiro da NASA, é recrutado para liderar uma missão espacial que atravessa um buraco de minhoca próximo a Saturno, com o objetivo de explorar planetas em outra galáxia que possam ser habitáveis. fonte: adoro cinema", 22.0));
        func.incluirFilme(new Filme("The Dark Knight", 152.0, "Preocupado com as ações de um super-herói com poderes quase divinos e sem restrições, o formidável e implacável vigilante de Gotham City enfrenta o mais adorado salvador de Metrópolis, enquanto todos se questionam sobre o tipo de herói que o mundo realmente precisa. E com Batman e Superman em guerra um com o outro, surge uma nova ameaça, colocando a humanidade sob um risco maior do que jamais conheceu. fonte: fandom", 18.0));

        System.out.println("Total de filmes no catálogo: " + CatalogoFilmes.getInstancia().getTotalFilmes());

        System.out.println("\n=== Objetos ===");
        System.out.println(sala);
        System.out.println(sessao);
        System.out.println(usuario);
        System.out.println(estudante);
        System.out.println(critico);
    }
}