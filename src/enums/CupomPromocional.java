package enums;

public enum CupomPromocional {
    DESCONTO10("PROMO10", 0.10),
    DESCONTO20("PROMO20", 0.20),
    DESCONTO50("METADE50", 0.50);

    private final String nome;
    private final double desconto;

    CupomPromocional(String nome, double desconto) {
        this.nome = nome;
        this.desconto = desconto;
    }

    public String getNome() { return nome; }
    public double getDesconto() { return desconto; }

    @Override
    public String toString() {
        return nome + " - " + (int)(desconto * 100) + "% de desconto";
    }
}