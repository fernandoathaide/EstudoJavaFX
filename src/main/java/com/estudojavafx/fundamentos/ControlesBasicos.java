package com.estudojavafx.fundamentos;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Exemplo de controles básicos e manipulação de eventos
 * Basic controls and event handling example
 * 
 * Demonstra o uso de TextField, Button, Label e eventos simples.
 */
public class ControlesBasicos extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Criar controles
        Label lblNome = new Label("Digite seu nome:");
        TextField txtNome = new TextField();
        txtNome.setPromptText("Seu nome aqui...");
        
        Button btnSaudar = new Button("Cumprimentar");
        Label lblSaudacao = new Label();
        
        // Configurar evento do botão
        btnSaudar.setOnAction(e -> {
            String nome = txtNome.getText();
            if (nome.trim().isEmpty()) {
                lblSaudacao.setText("Por favor, digite um nome!");
            } else {
                lblSaudacao.setText("Olá, " + nome + "! Bem-vindo ao JavaFX!");
            }
        });
        
        // Criar layout vertical
        VBox root = new VBox(10); // 10px de espaçamento
        root.getChildren().addAll(lblNome, txtNome, btnSaudar, lblSaudacao);
        root.setStyle("-fx-padding: 20px; -fx-alignment: center;");
        
        // Configurar cena e janela
        Scene scene = new Scene(root, 350, 200);
        primaryStage.setTitle("JavaFX - Controles Básicos");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}