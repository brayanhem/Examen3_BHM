package Modelo;

public class DatoInvalidoException extends Exception {
    public DatoInvalidoException(String mensaje){
        super(mensaje);//Se guarda el mensaje en la clase exception
    }
}
