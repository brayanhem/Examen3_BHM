package Modelo;

public class Automovil extends Vehiculo{
    //Se llama al constructor de la clase padre con super
    public Automovil(String placas, String marca, String modelo, int cajon){
        super(placas,marca,modelo,cajon);
    }
    //Implementacion del metodo abstracto que viene de Vehiculo
    @Override
    public double calcularTarifa() {
        return 30;
    }

    @Override
    public String toString(){
        return "Automovil |" + super.toString();
    }
}
