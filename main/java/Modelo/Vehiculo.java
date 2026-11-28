package Modelo;

public abstract class Vehiculo {

    //Atributos privado
    private String placas;
    private String marca;
    private String modelo;
    private int cajon;//Aqui va el numero de cajon donde esta estacionado

    //Constructor que recibe los datos del vehicilo
    public Vehiculo(String placas, String marca, String modelo, int cajon) {
        this.placas = placas;
        this.marca = marca;
        this.modelo = modelo;
        this.cajon = cajon;
    }

    //Metodos de acceso getters
    public String getPlacas() {
        return placas;
    }
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getCajon() {
        return cajon;
    }

}
