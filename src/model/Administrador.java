package model;

import java.io.*;

public class Administrador extends Base implements GerenciaFilmes {
    private double salario;
    private int id;

    private static Usuario[] listaUsuarios = new Usuario[100];
    private static int totalUsuarios = 0;
    private static final String ARQUIVO_USUARIOS = "usuarios.txt";

    public Administrador(String nome, int idade, String email, double salario, int id) {
        super(nome, idade, email);
        this.salario = salario;
        this.id = id;
    }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @Override
    public void adicionarUsuario() {
        System.out.println("Administrador adicionou um usuário.");
    }

    @Override
    public void alterarUsuario() {
        System.out.println("Administrador alterou um usuário.");
    }

    // ✅ Versão real com persistência
    public void adicionarUsuario(Usuario usuario) {
        if (totalUsuarios < listaUsuarios.length) {
            listaUsuarios[totalUsuarios] = usuario;
            totalUsuarios++;
            salvarUsuarios();
            System.out.println("Usuário " + usuario.getUser() + " adicionado.");
        } else {
            System.out.println("Limite de usuários atingido.");
        }
    }

    public void alterarUsuario(Usuario usuario) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (listaUsuarios[i].getCpf().equals(usuario.getCpf())) {
                listaUsuarios[i] = usuario;
                salvarUsuarios();
                System.out.println("Usuário alterado com sucesso.");
                return;
            }
        }
        System.out.println("Usuário não encontrado.");
    }

    public void excluirUsuario(String cpf) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (listaUsuarios[i].getCpf().equals(cpf)) {
                for (int j = i; j < totalUsuarios - 1; j++) {
                    listaUsuarios[j] = listaUsuarios[j + 1];
                }
                listaUsuarios[totalUsuarios - 1] = null;
                totalUsuarios--;
                salvarUsuarios();
                System.out.println("Usuário excluído com sucesso.");
                return;
            }
        }
        System.out.println("Usuário não encontrado.");
    }

    // ✅ Salva todos os usuários no arquivo
    private void salvarUsuarios() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_USUARIOS))) {
            for (int i = 0; i < totalUsuarios; i++) {
                writer.write(listaUsuarios[i].toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar usuários: " + e.getMessage());
        }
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