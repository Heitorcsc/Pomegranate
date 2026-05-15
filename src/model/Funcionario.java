package model;

public class Funcionario implements GerenciaFilmes {
    private double salario;
    private static Filme[] catalogo = new Filme[100];
    private static int totalFilmes = 0;

    public Funcionario(double salario){
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public void incluirFilme(Filme filme){
        if (totalFilmes < catalogo.length) {
            
        }

    }

    
    @Override
    public void excluirFilme(String nome){

    }

    
    @Override
    public void alterarFilme(Filme filme){

    }

    
    
    
}
