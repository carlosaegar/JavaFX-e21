package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Optional;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Button boton = new Button("Ingresa el texto");

        boton.setOnAction(event -> {
            TextInputDialog dialogo = new TextInputDialog("Escribe aqui");
            dialogo.setTitle("Entrada de texto");
            dialogo.setHeaderText("Escribe tu mensaje:");
            dialogo.setContentText("Texto:");

            Optional<String> resultado = dialogo.showAndWait();

            resultado.ifPresentOrElse(
                    texto -> System.out.println("Texto ingresado: " + texto),
                    ()    -> System.out.println("dialogo cancelado.")
            );
        });

        VBox vbox = new VBox(15, boton);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        stage.setScene(new Scene(vbox, 300, 150));
        stage.setTitle("Entrada de texto");
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}