package com.template.main;

import com.template.controller.FabricaControllers;
import com.template.controller.MainController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource(
                        "/com/template/main.fxml"
                )
        );

        loader.setControllerFactory(controllerClass -> {

            if (controllerClass.equals(MainController.class)) {
                return FabricaControllers.criarMainController();
            }

            try {
                return controllerClass
                        .getDeclaredConstructor()
                        .newInstance();

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        Scene scene = new Scene(
                loader.load(),
                700,
                550
        );

        stage.setTitle("Gerenciamento de Streamers");
        stage.setScene(scene);
        stage.setResizable(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}