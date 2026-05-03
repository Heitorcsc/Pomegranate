package service;
import java.util.ArrayList;
import model.Bilhete;
import model.Usuario;

public class Compra {
    private ArrayList <Bilhete> bilhetes = new ArrayList<> ();
    private ArrayList <String> itens = new ArrayList<> ();
    private Usuario usuario;
    private double valorDaCompra;


    public void adicionarBilhete(Bilhete bilhete ){
        bilhetes.add( bilhete);

    }
    
}