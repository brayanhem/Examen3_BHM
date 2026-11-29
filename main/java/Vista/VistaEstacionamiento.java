package Vista;

import Controlador.ControladorEstacionamiento;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class VistaEstacionamiento extends Application {

    private ControladorEstacionamiento controlador;//Controlador creado
    private Stage ventana;//Se usara para abir el selector de archivos

    private TextField campoPlacas;
    private TextArea areaTexto;
    @Override
    public void start(Stage stage){
        ventana = stage;
        controlador = new ControladorEstacionamiento();

        Label etiqueta = new Label("Placas: ");
        campoPlacas = new TextField();
        campoPlacas.setPromptText("Escribe las placas del vehiculo");

        //Creacion del area de texto donde salen los registros
        areaTexto = new TextArea();
        areaTexto.setEditable(false);//Solo mostrar informacion sin posibiliadad de editarla
        areaTexto.setPrefHeight(300);

        //Creacion de los botones
        Button botonCargar = new Button("Cargar archivo");
        Button botonMostrar = new Button("Mostrar vehículos");
        Button botonBuscar = new Button("Buscar");
        Button botonRetirar = new Button("Retirar");
        Button botonGuardar = new Button("Guardar archivo");

        //Acciones de los botones que se le estaran pidiendo al controlador y mostrara su respuesta
        botonCargar.setOnAction(e->elegirArchivoYCargar());
        botonMostrar.setOnAction(e -> areaTexto.setText(controlador.mostrarVehiculos()) );
        botonBuscar.setOnAction(e-> areaTexto.setText(controlador.buscarVehiculo(campoPlacas.getText())));
        botonRetirar.setOnAction(e->areaTexto.setText(controlador.retirarVehiculo(campoPlacas.getText())));
        botonGuardar.setOnAction(e->areaTexto.setText(controlador.guardarArchivo()));

        //Distribucion de botones y araas de texto
        HBox filaBotones=new HBox(10, botonCargar, botonMostrar,botonBuscar,botonRetirar,botonGuardar);
        VBox contenedor = new VBox(10,etiqueta,campoPlacas,filaBotones,areaTexto);
        contenedor.setPadding(new Insets(15));

        Scene escena = new Scene(contenedor,720,460);
        stage.setTitle("Administracion de Estacionamientos");
        stage.setScene(escena);
        stage.show();
    }

    //Abre el selector de archivos y le pasa la ruta
    //a nuestro controlador
    private void elegirArchivoYCargar() {
        FileChooser selector = new FileChooser();
        selector.setTitle("Selecciona el archivo de vehículos");
        File archivo = selector.showOpenDialog(ventana);

        if (archivo == null) {
            return;   // el sario cancela
        }

        areaTexto.setText(controlador.cargarArchivo(archivo.getAbsolutePath()));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
