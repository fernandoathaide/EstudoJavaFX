package com.estudojavafx.fundamentos;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Exemplo básico de JavaFX - Hello World
 * Basic JavaFX example - Hello World
 * 
 * Este é o exemplo mais simples de uma aplicação JavaFX.
 * Demonstra a estrutura básica: Application, Stage, Scene e Node.
 */
public class HelloWorld extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Criar um label com texto de saudação
        Label label = new Label("Olá, JavaFX! / Hello, JavaFX!");
        
        // Criar um layout (StackPane centraliza o conteúdo)
        StackPane root = new StackPane();
        root.getChildren().add(label);
        
        // Criar uma cena com o layout
        Scene scene = new Scene(root, 400, 200);
        
        // Configurar o palco (janela principal)
        primaryStage.setTitle("JavaFX - Hello World");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}