package Modelo;

public class Motocicleta extends Vehiculo {
    //Se llama al constructor de la clase padre con super
    public Motocicleta(String placas, String marca, String modelo, int cajon) {
        super(placas, marca, modelo, cajon);
    }
    //Implementacion del metodo abstracto que viene de Vehiculo
    public double calcularTarifa() {
        return 15;
    }

    @Override
    public String toString()
    {
        return "Motocicleta |"+super.toString();
    }
}
