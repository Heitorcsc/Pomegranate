package model;
// essa é a nossa classe pra aplicar padroes de projeto Singleton que permite um acesso unico a instancia dos filmes ai aqui o adm e o funcionario acessam
public class CatalogoFilmes {

    private static CatalogoFilmes instancia;

    private Filme[] catalogo;
    private int totalFilmes;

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
                System.out.println("Filme alterado com sucesso!");
                return;
            }
        }
        System.out.println("Filme não encontrado.");
    }

    public Filme[] getCatalogo() {
        return catalogo;
    }

    public int getTotalFilmes() {
        return totalFilmes;
    }
}