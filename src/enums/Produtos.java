package enums;

public enum Produtos {
    PIPOCA_PEQUENA("Pipoca Pequena", 12.00),
    PIPOCA_GRANDE("Pipoca Grande", 18.00),
    REFRIGERANTE("Refrigerante", 10.00),
    AGUA("Água", 6.00),
    CHOCOLATE("Chocolate", 8.00),
    NACHOS("Nachos", 15.00);

    private final String nome;
    private final double valor;

    Produtos(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() { return nome; }
    public double getValor() { return valor; }

    @Override
    public String toString() {
        return nome + " - R$" + valor;
    }
}