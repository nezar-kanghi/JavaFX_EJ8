package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Ejercicio_8 extends Application {

    @Override
    public void start(Stage stage) {

        //1 CONTROLES
        Label etiqueta = new Label("El texto aparecerá aquí");
        TextField campo = new TextField();
        Button boton = new Button("Mostrar texto");

        //2 EVENTO — qué pasa cuando pulsas el botón
        boton.setOnAction(event -> {
            String textoEscrito = campo.getText();  // leer lo que hay en el campo
            etiqueta.setText(textoEscrito);          // ponerlo en la etiqueta
        });

        //3 LAYOUT — organizar los controles en columna
        VBox layout = new VBox(10);          // 10 = píxeles de separación entre elementos
        layout.getChildren().addAll(etiqueta, campo, boton);

        //4 SCENE — el escenario que contiene el layout
        Scene scene = new Scene(layout, 350, 150);

        //5 STAGE — la ventana
        stage.setTitle("Ejercicio 8");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(); // arranca la aplicación JavaFX
    }
}