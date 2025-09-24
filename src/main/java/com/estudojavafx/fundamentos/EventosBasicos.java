package com.estudojavafx.fundamentos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Exemplo de diferentes tipos de eventos em JavaFX
 * Different types of JavaFX events example
 * 
 * Demonstra eventos de clique, seleção e mudança de estado.
 */
public class EventosBasicos extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Label para mostrar mensagens
        Label lblStatus = new Label("Status: Aplicação iniciada");
        
        // Botões com diferentes tipos de eventos
        Button btnClique = new Button("Clique em mim!");
        btnClique.setOnAction(e -> lblStatus.setText("Status: Botão foi clicado!"));
        
        Button btnMouseEnter = new Button("Passe o mouse aqui");
        btnMouseEnter.setOnMouseEntered(e -> lblStatus.setText("Status: Mouse entrou no botão"));
        btnMouseEnter.setOnMouseExited(e -> lblStatus.setText("Status: Mouse saiu do botão"));
        
        // CheckBox com evento
        CheckBox chkNotificacoes = new CheckBox("Receber notificações");
        chkNotificacoes.setOnAction(e -> {
            if (chkNotificacoes.isSelected()) {
                lblStatus.setText("Status: Notificações ativadas");
            } else {
                lblStatus.setText("Status: Notificações desativadas");
            }
        });
        
        // RadioButtons com grupo
        Label lblIdioma = new Label("Escolha o idioma:");
        ToggleGroup grupoIdioma = new ToggleGroup();
        
        RadioButton rbPortugues = new RadioButton("Português");
        RadioButton rbIngles = new RadioButton("English");
        RadioButton rbEspanhol = new RadioButton("Español");
        
        rbPortugues.setToggleGroup(grupoIdioma);
        rbIngles.setToggleGroup(grupoIdioma);
        rbEspanhol.setToggleGroup(grupoIdioma);
        
        rbPortugues.setSelected(true); // Seleção padrão
        
        // Evento para mudança de idioma
        grupoIdioma.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle != null) {
                RadioButton rb = (RadioButton) newToggle;
                lblStatus.setText("Status: Idioma selecionado - " + rb.getText());
            }
        });
        
        // Layout
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(
            lblStatus,
            btnClique,
            btnMouseEnter,
            chkNotificacoes,
            lblIdioma,
            rbPortugues,
            rbIngles,
            rbEspanhol
        );
        
        // Configurar cena e janela
        Scene scene = new Scene(root, 400, 350);
        primaryStage.setTitle("JavaFX - Eventos Básicos");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}