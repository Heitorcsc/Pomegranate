package model;

public class Funcionario extends Base implements GerenciaFilmes {
    private double salario;
    private static Filme[] catalogo = new Filme[100];
    private static int totalFilmes = 0;

    public Funcionario(String nome, int idade, String email, double salario){
        super(nome, idade, email);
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
            catalogo[totalFilmes] = filme;
            ++totalFilmes;
            System.out.println("Filme incluido com sucesso!");
        }
        else {
            System.out.println("Catálogo cheio!");
        }

    }

    
    @Override
    public void excluirFilme(String nome){
        for(int i = 0; i < totalFilmes; i++ ) {
            if (catalogo[i].getNome().equalsIgnoreCase(nome)) {
                for(int j = i; j < totalFilmes - 1; j++){
                    catalogo[j] = catalogo[j + 1];
                }

                catalogo[totalFilmes - 1] = null;
                totalFilmes--;
                System.out.println("Filme adicionado");
                return;
            }
        }

        System.out.println("Filmes não encontrado");

    }

    
    @Override
    public void alterarFilme(Filme filme){
        
    for (int i = 0; i < totalFilmes; i++) {
        
        
        if (catalogo[i].getNome().equalsIgnoreCase(filme.getNome())) {
            

            catalogo[i] = filme;
            
            System.out.println("Filme '" + filme.getNome() + "' alterado com sucesso!");
            return;
        }
    }
    
   
    System.out.println("Erro: Filme '" + filme.getNome() + "' não encontrado para alteração.");

    }

    public void adicionarUsuario(){}

    public void alterarUsuario(){}
    
    
}
