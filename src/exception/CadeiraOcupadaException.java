package exception;

public class CadeiraOcupadaException extends VendasException {
    public CadeiraOcupadaException() {
        super(VendasException.POLTRONA_SELECIONADA);
    }
}