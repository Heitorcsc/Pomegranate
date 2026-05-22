package model;

public class Funcionario extends Base implements GerenciaFilmes {
    private double salario;

    public Funcionario(String nome, int idade, String email, double salario) {
        super(nome, idade, email);
        this.salario = salario;
    }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    
    @Override
    public void adicionarUsuario() {
        System.out.println("Funcionário adicionou um usuário.");
    }

    @Override
    public void alterarUsuario() {
        System.out.println("Funcionário alterou um usuário.");
    }

    public void adicionarUsuario(Usuario usuario) {
        CatalogoFilmes.getInstancia(); 
        System.out.println("Funcionário adicionou o usuário: " + usuario.getUser());
    }

    public void alterarUsuario(Usuario usuario) {
        System.out.println("Funcionário alterou o usuário: " + usuario.getUser());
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