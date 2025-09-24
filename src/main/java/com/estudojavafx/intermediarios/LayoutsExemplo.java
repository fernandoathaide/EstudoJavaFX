package com.estudojavafx.intermediarios;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Demonstração dos principais layouts do JavaFX
 * JavaFX main layouts demonstration
 * 
 * Mostra VBox, HBox, GridPane e BorderPane em uma única aplicação.
 */
public class LayoutsExemplo extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Layout principal - BorderPane
        BorderPane root = new BorderPane();
        
        // Topo - HBox com botões
        HBox topBox = new HBox(10);
        topBox.setPadding(new Insets(10));
        topBox.getChildren().addAll(
            new Button("Arquivo"),
            new Button("Editar"),
            new Button("Visualizar"),
            new Button("Ajuda")
        );
        root.setTop(topBox);
        
        // Esquerda - VBox com opções
        VBox leftBox = new VBox(10);
        leftBox.setPadding(new Insets(10));
        leftBox.setStyle("-fx-background-color: #f0f0f0;");
        leftBox.getChildren().addAll(
            new Label("Opções:"),
            new Button("Opção 1"),
            new Button("Opção 2"),
            new Button("Opção 3")
        );
        root.setLeft(leftBox);
        
        // Centro - GridPane com formulário
        GridPane centerGrid = new GridPane();
        centerGrid.setPadding(new Insets(20));
        centerGrid.setHgap(10);
        centerGrid.setVgap(10);
        
        // Adicionar controles ao grid
        centerGrid.add(new Label("Nome:"), 0, 0);
        centerGrid.add(new javafx.scene.control.TextField(), 1, 0);
        
        centerGrid.add(new Label("Email:"), 0, 1);
        centerGrid.add(new javafx.scene.control.TextField(), 1, 1);
        
        centerGrid.add(new Label("Telefone:"), 0, 2);
        centerGrid.add(new javafx.scene.control.TextField(), 1, 2);
        
        Button btnSalvar = new Button("Salvar");
        Button btnLimpar = new Button("Limpar");
        HBox buttonBox = new HBox(10, btnSalvar, btnLimpar);
        centerGrid.add(buttonBox, 1, 3);
        
        root.setCenter(centerGrid);
        
        // Rodapé - Label de status
        Label statusLabel = new Label("Pronto");
        statusLabel.setPadding(new Insets(5));
        statusLabel.setStyle("-fx-background-color: #e0e0e0;");
        root.setBottom(statusLabel);
        
        // Configurar eventos dos botões
        btnSalvar.setOnAction(e -> statusLabel.setText("Dados salvos com sucesso!"));
        btnLimpar.setOnAction(e -> statusLabel.setText("Formulário limpo"));
        
        // Configurar cena e janela
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setTitle("JavaFX - Layouts Exemplo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}