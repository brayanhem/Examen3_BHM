package Controlador;

import Modelo.Estacionamiento;
import Modelo.Vehiculo;

import java.io.*;
import java.util.*;

public class ControladorEstacionamiento {

    private Estacionamiento estacionamiento;//Es el modelo
    private String rutaGuardado;//Archivo donde se guardaron los vehiculos validos

    public ControladorEstacionamiento(){
        estacionamiento = new Estacionamiento();
        rutaGuardado = "vehiculos_guardados.txt";
    }

    //Boton "Cargar Archivo" cargara los registro del archivo indicado
    public String cargarArchivo(String ruta){
        int antes= estacionamiento.getCantidad();
        estacionamiento.cargar(ruta);
        int cargados= estacionamiento.getCantidad()-antes;

        String texto= "Vehiculos cargados: "+cargados+"\n";
        texto=texto+"Registros con error de validacion: "+estacionamiento.getErrores().size()+"\n";
        texto=texto+armarTextoErrores(estacionamiento.getErrores());

        //Error de Archivo que se muestra aparte de os de validacion
        if(!estacionamiento.getErrorArchivo().isEmpty()){
            texto=texto+"\n"+estacionamiento.getErrorArchivo()+"\n";
        }
        return texto;
    }

    //Boton "Mostrar Vehiculos" cada vehiculo calcula su tarifa(polimorfismo
    public String mostrarVehiculos(){
        ArrayList<Vehiculo>lista=estacionamiento.getVehiculos();

        if(lista.isEmpty()){
            return "No hay vehiculos en el estacionamiento";
        }

        String texto="Vehiculos en el estacionamiento:"+lista.size()+"\n\n";
        for(Vehiculo v:lista){
            //v es del tipo de Vehiculo, calcularTarifca() se sigue ejecutando desde
            //Automovil o desde Motocicleta segun el objeto real
            texto=texto+v+"|Tarifa: $"+ v.calcularTarifa()+"\n";
        }
        return texto;
    }

    //Boton "Buscar" busca por las placas ingresadas
    public String buscarVehiculo(String placas) {
        placas = placas.trim();
        if (placas.isEmpty()) {
            return "Escribe las placas que quieres buscar.";
        }

        Vehiculo v = estacionamiento.buscar(placas);
        if (v == null) {
            return "No se encontró ningún vehículo con las placas " + placas.toUpperCase();
        }
        return "Vehículo encontrado:\n" + v + " | Tarifa: $" + v.calcularTarifa();
    }

    //Boton "Retirar" retira por las placas que se ingresen
    public String retirarVehiculo(String placas) {
        placas = placas.trim();
        if (placas.isEmpty()) {
            return "Escribe las placas del vehículo que quieres retirar.";
        }

        Vehiculo v = estacionamiento.retirar(placas);
        if (v == null) {
            return "No se encontró ningún vehículo con las placas " + placas.toUpperCase();
        }
        return "Vehículo retirado:\n" + v + "\nTarifa a cobrar: $" + v.calcularTarifa();
    }

    //Boton "Guardar Archivo" guarda y luego comprueba que se puede recuperar
    public String guardarArchivo() {
        estacionamiento.guardar(rutaGuardado);
        if (!estacionamiento.getErrorArchivo().isEmpty()) {
            return estacionamiento.getErrorArchivo();
        }

        // Se crea una nueva instancia y se cargan los datos guardados
        Estacionamiento nuevo = new Estacionamiento();
        nuevo.cargar(rutaGuardado);

        String texto = "Se guardaron " + estacionamiento.getCantidad() + " vehículos en " + rutaGuardado + "\n";
        texto = texto + "Ruta completa: " + new File(rutaGuardado).getAbsolutePath() + "\n";
        texto = texto + "Recuperados en una nueva instancia: " + nuevo.getCantidad() + "\n\n";
        for (Vehiculo v : nuevo.getVehiculos()) {
            texto = texto + v + " | Tarifa: $" + v.calcularTarifa() + "\n";
        }
        return texto;
    }

    //Convierte la lista de errores en un solo texto
    //un error por linea
    public String armarTextoErrores(ArrayList<String> errores){
        String texto="";
        for(String error:errores){
            texto=texto+error+"\n";
        }
        return texto;
    }

}
