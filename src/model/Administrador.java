package model;

public class Administrador extends Base implements GerenciaFilmes {
        private double salario;
    private int id;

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
        CatalogoFilmes.getInstancia().incluirFilme(filme);
    }

    @Override
    public void excluirFilme(String nome) {
        CatalogoFilmes.getInstancia().excluirFilme(nome);
    }

    @Override
    public void alterarFilme(Filme filme) {
        CatalogoFilmes.getInstancia().alterarFilme(filme);
    }

}
