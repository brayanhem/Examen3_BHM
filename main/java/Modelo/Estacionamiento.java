package Modelo;

import java.io.*;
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

    //Busca un vehiculo por medio de sus placas
    //Regresara null si no existe
    public Vehiculo buscar(String placas){
        String clave=placas.trim().toUpperCase();
        return vehiculos.get(clave);
    }

    //Retira un vehiculo por sus placas
    //Regresa el vehiculo retirado o null si no existia
    public Vehiculo retirar(String placas){
        String clave=placas.trim().toUpperCase();
        return vehiculos.get(clave);
    }

    //Regresa todos los vehiculos para mostrarlos en pantalla
    public ArrayList<Vehiculo> getVehiculos(){
        ArrayList<Vehiculo> lista = new ArrayList<Vehiculo>();
        for (int cajon = 1; cajon <= totalCajones; cajon++) {
            for (Vehiculo v : vehiculos.values()) {
                if (v.getCajon() == cajon) {
                    lista.add(v);
                }
            }
        }
        return lista;
    }


    public int getCantidad(){
        return vehiculos.size();
    }

    //Regresa los erorers de validacion de la ultima carga que se realice
    public ArrayList<String> getErrores(){
        return errores;
    }

    //Regresa el error de archivo de la ultima carga o guardado pone " " sin no hubo
    public String getErrorArchivo(){
        return errorArchivo;
    }

    //Revisa si un cajon ya esta ocupado por algun vehiculo
    private boolean cajonOcupado(int cajon){
        for(Vehiculo v: vehiculos.values()){
            if(v.getCajon()==cajon){
                return true;
            }
        }
        return false;
    }

    //Validadcion del registro\\

    //Revisa una linea y si es correcta, agrega el vehiculo
    //Si algo esta mal, lanza DatoInvalidoException con el motivo.
    private void procesarLinea(String linea)throws DatoInvalidoException{
        //El -1 hace que split tambien cuente los campos vacios del final
        String[]campos=linea.split(";",-1);

        //1-Numero correcto de campos: tipo;placas;marca;modelo;cajon
        if(campos.length != 5){
            throw new DatoInvalidoException("Numero incorrecto de campos, hay"
                    +campos.length+"en vez de 5");
        }

        //2-Ningun campo puede estar vacio
        for(int i=0; i<campos.length; i++){
            campos[i]=campos[i].trim();
            if(campos[i].isEmpty()){
                throw new DatoInvalidoException("Hay un campo vacio");
            }
        }

        String tipo=campos[0].toUpperCase();
        String placas=campos[1].toUpperCase();
        String marca=campos[2];
        String modelo=campos[3];

        //3-Tipo de vehiculo conocido
        boolean esAuto=tipo.equals("AUTO")||tipo.equals("AUTOMOVIL");
        boolean esMoto=tipo.equals("MOTO")||tipo.equals("MOTOCICLETA");
        if(!esAuto && !esMoto) {
            throw new DatoInvalidoException("Tipo incorrecto" + campos[0]);
        }

        //4-El cajon debe de ser numero
        int cajon;
        try{
            cajon=Integer.parseInt(campos[4]);
        }catch(NumberFormatException e){
            throw new DatoInvalidoException("El cajon no es un numero" + campos[4]);
        }

        //5-El cajon debe estar entre 1 y 10
        if (cajon<1||cajon > totalCajones){
            throw new DatoInvalidoException("Cajon fuera del rango (1 a"+totalCajones+ cajon);
        }

        //6-Placas no repetidas
        if(vehiculos.containsKey(placas)){
            throw new DatoInvalidoException("Placas duplicadas:"+placas);
        }

        //7-Cajon no ocupado
        if(cajonOcupado(cajon)){
            throw new DatoInvalidoException("El cajon"+ cajon + "ya ocupado");
        }

        //Si todo esta bien se crea el vehiculo segun su tipo y se guarda
        Vehiculo nuevo;
        if(esAuto){
            nuevo=new Automovil(placas,marca,modelo,cajon);
        }else{
            nuevo=new Motocicleta(placas,marca,modelo,cajon);
        }
        vehiculos.put(placas,nuevo);
    }

    //Metodos de la interfaz GestionArchivos\\

    //Lee el archivo linea por linea. Si una linea es invalida se anota el
    //error y se seguira con la siguiente
    @Override
    public void cargar(String ruta) {
        errores.clear();
        errorArchivo = "";
        BufferedReader lector=null;

        try{
            lector=new BufferedReader(new FileReader(ruta));
            String linea;
            int numeroLinea=0;

            while ((linea=lector.readLine())!=null){
                numeroLinea++;
                //Error de validacion solo se omite este registro
                try{
                    procesarLinea(linea);
                }catch(DatoInvalidoException e){
                    errores.add("Linea "+numeroLinea+": "+e.getMessage());
                }
            }
        }catch(IOException e){
            //Error de lectura del archivo
            errorArchivo = "Error al leer el archivo"+e.getMessage();
        }finally{
            //Se cierra el archivo, haya o no haya errores
            try{
                if(lector!=null){
                    lector.close();
                }
            }catch(IOException e){
                errorArchivo = "Error al cerrar el archivo"+e.getMessage();
            }
        }
    }

    //Escribe un vehiculo por linea
    //tipo;placas;marca,modelo,cajon
    @Override
    public void guardar(String ruta) {
        errorArchivo = "";
        BufferedWriter escritor=null;

        try{
            escritor=new BufferedWriter(new FileWriter(ruta));
            for(Vehiculo v: getVehiculos()){
                String tipo="AUTO";
                //Se revisa con instanceof que tipo de vehiculo es
                if(v instanceof Motocicleta){
                    tipo="MOTO";
                }
                escritor.write(tipo+";"+v.getPlacas()+";"+v.getMarca()+";"+v.getModelo()+";"+v.getCajon());
                escritor.newLine();
            }

        }catch (IOException e){
            //Error de Escritura del archivo
            errorArchivo = "Error al guardar el archivo"+e.getMessage();
        }finally{
            try{
                if(escritor!=null){
                    escritor.close();
                }
            }catch(IOException e){
                errorArchivo = "Error al cerrar el archivo"+e.getMessage();
            }
        }
    }
}
