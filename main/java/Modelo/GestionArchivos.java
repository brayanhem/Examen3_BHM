package Modelo;

public interface GestionArchivos {
    //Guardara los vehiculos en el archivo de la ruta que se indique
    void guardar(String ruta);

    //Cargara los vehiculos en el archivo de la ruta que se indique
    void cargar(String ruta);
}
