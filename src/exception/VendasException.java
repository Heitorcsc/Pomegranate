package exception;
public class VendasException extends Exception { 

    public static final String PASSOU_DA_HORA = "O horário de venda já passou.";
    public static final String POLTRONA_SELECIONADA = "Essa poltrona já foi selecionada.";
    public static final String FILME_NAO_CARTAZ = "Esse filme não está mais disponível.";
    
    public VendasException(String message){
        super(message);
    }

}