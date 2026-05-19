package model;

public class Administrador extends Base implements GerenciaFilmes {
        private double salario;
    private int id;

    
    private static Filme[] catalogo = new Filme[100];
    private static int totalFilmes = 0;

    public Administrador(String nome, int idade, String email, double salario, int id) {
        super(nome, idade, email);
        this.salario = salario;
        this.id = id;
    }

    public double getSalario() {
        return salario; 
    }
    public void setSalario(double salario) { 
        this.salario = salario; 
    }

    public int getId() { 
        return id; 
    }
    public void setId(int id) { 
        this.id = id; 
    }

    
    @Override
    public void adicionarUsuario() {
        System.out.println("Administrador adicionou um usuário.");
    }

    @Override
    public void alterarUsuario() {
        System.out.println("Administrador alterou um usuário.");
    }

    
    public void excluirUsuario(String nome) {
        System.out.println("Administrador excluiu o usuário: " + nome);
    }

    @Override
    public void incluirFilme(Filme filme) {
        if (totalFilmes < catalogo.length) {
            catalogo[totalFilmes] = filme;
            totalFilmes++;
            System.out.println("Filme incluído com sucesso!");
        } else {
            System.out.println("Catálogo cheio!");
        }
    }

    @Override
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

    @Override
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

}
