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

    //Metodo abstracto, cada tipo de vehiculo calculara su tarifa
    //En este caso cada clase que lo herede estara obligada a implementar este metodo
    public abstract double calcularTarifa();

    //Texto con los datos del vehiculo
    @Override
    public String toString() {
        return "Cajon"+cajon+"| Placas: "+placas+"| Marca: "+marca+"| Modelo: "+modelo;
    }
}
