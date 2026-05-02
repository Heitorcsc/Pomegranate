package model;
import service.Compra;

public class Usuario {
    
    
    private String user;
    private String cpf;
    private String senha;
    private int idade;
    private char sexo;
    private String email;
    private String nomeCartao;
    private String numeroCartao;
    private String codigoVerificadorCartao;


    public Usuario(String user, String cpf, String senha, int idade, char sexo, String email, String nomeCartao, String numeroCartao, String codigoVerificadorCartao) {
        this.user = user;
        this.cpf = cpf;
        this.senha = senha;
        this.idade = idade;
        this.sexo = sexo;
        this.email = email;
        this.nomeCartao = nomeCartao;
        this.numeroCartao = numeroCartao;
        this.codigoVerificadorCartao = codigoVerificadorCartao;
    }

    
    public void realizarCompra(Compra compra) {
        
    }

    public void alterarCompra(Compra compra) {
        
    }

    public void cancelarCompra(Compra compra) {
        
    }

    
    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getSenha() {
        return senha;
    }


    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNomeCartao() {
        return nomeCartao;
    }

    public void setNomeCartao(String nomeCartao) {
        this.nomeCartao = nomeCartao;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public String getCodigoVerificadorCartao() {
        return codigoVerificadorCartao;
    }

    public void setCodigoVerificadorCartao(String codigoVerificadorCartao) {
        this.codigoVerificadorCartao = codigoVerificadorCartao;
    }

    
    public void setSenha(String senha) {
    if (senha != null && senha.length() >= 6) {
        this.senha = senha;
    } else {
        System.out.println("Senha deve ter no mínimo 6 caracteres");
    }
}

    @Override
    public String toString(){
        return "Usuário: " + user +
        " | Cpf: " + cpf +
        " | Email : " + email +
        " | Idade: " + idade;
    }
}
