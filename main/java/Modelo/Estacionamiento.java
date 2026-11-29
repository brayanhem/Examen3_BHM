package Modelo;

import java.util.ArrayList;
import java.util.HashMap;

public class Estacionamiento implements GestionArchivos {

    //HashMap guardara referencias de tipo Vehiculo, pero dentro de el
    //ouede haber objetos Automovul y Motocicleta
    private HashMap<String,Vehiculo> vehiculos;
    //Aqui estan los errores de Validaacion de la ultima carga realizada
    //sera uno por registro invalido
    private ArrayList<String> errores;
    //Aqui estaran los erores de lectura y escritura del archivo
    //Este lo hice aparte de los errores de validacion, estara vacio si no hubo problema
    private String errorArchivo;
    //Cantidad de cajones del estacionamiento
    private int totalCajones;

    public Estacionamiento(){
        vehiculos = new HashMap<String,Vehiculo>();
        errores = new ArrayList<String>();
        errorArchivo = "";
        totalCajones = 10;
    }



    @Override
    public void guardar(String ruta) {

    }

    @Override
    public void cargar(String ruta) {

    }
}
