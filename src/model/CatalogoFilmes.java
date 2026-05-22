package model;

import java.io.*;

// Singleton que permite acesso único à instância dos filmes
public class CatalogoFilmes {

    private static CatalogoFilmes instancia;

    private Filme[] catalogo;
    private int totalFilmes;

    private static final String ARQUIVO_FILMES = "filmes.txt";

    private CatalogoFilmes() {
        catalogo = new Filme[100];
        totalFilmes = 0;
    }

    public static CatalogoFilmes getInstancia() {
        if (instancia == null) {
            instancia = new CatalogoFilmes();
        }
        return instancia;
    }

    public void incluirFilme(Filme filme) {
        if (totalFilmes < catalogo.length) {
            catalogo[totalFilmes] = filme;
            totalFilmes++;
            salvarFilmes();
            System.out.println("Filme incluído com sucesso!");
        } else {
            System.out.println("Catálogo cheio!");
        }
    }

    public void excluirFilme(String nome) {
        for (int i = 0; i < totalFilmes; i++) {
            if (catalogo[i].getNome().equalsIgnoreCase(nome)) {
                for (int j = i; j < totalFilmes - 1; j++) {
                    catalogo[j] = catalogo[j + 1];
                }
                catalogo[totalFilmes - 1] = null;
                totalFilmes--;
                salvarFilmes();
                System.out.println("Filme excluído com sucesso!");
                return;
            }
        }
        System.out.println("Filme não encontrado.");
    }

    public void alterarFilme(Filme filme) {
        for (int i = 0; i < totalFilmes; i++) {
            if (catalogo[i].getNome().equalsIgnoreCase(filme.getNome())) {
                catalogo[i] = filme;
                salvarFilmes();
                System.out.println("Filme alterado com sucesso!");
                return;
            }
        }
        System.out.println("Filme não encontrado.");
    }

    // ✅ Salva todos os filmes no arquivo
    private void salvarFilmes() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_FILMES))) {
            for (int i = 0; i < totalFilmes; i++) {
                writer.write(catalogo[i].toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar filmes: " + e.getMessage());
        }
    }

    public Filme[] getCatalogo() { return catalogo; }
    public int getTotalFilmes() { return totalFilmes; }
}