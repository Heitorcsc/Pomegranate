package enums;

public enum Salas {
    COMUM("Comum", 1.0),
    SALA_3D("3D", 1.2),
    SALA_XD("XD", 1.3),
    SALA_XD_3D("XD/3D", 1.4);

    private final String tipo;
    private final double multiplicador;

    Salas(String tipo, double multiplicador) {
        this.tipo = tipo;
        this.multiplicador = multiplicador;
    }

    public String getTipo() { return tipo; }
    public double getMultiplicador() { return multiplicador; }

    @Override
    public String toString() {
        return "Sala " + tipo + " (x" + multiplicador + ")";
    }
}