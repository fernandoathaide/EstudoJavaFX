package com.estudojavafx.avancados;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 * Exemplo de estilos CSS em JavaFX
 * JavaFX CSS styling example
 * 
 * Demonstra como aplicar estilos CSS dinâmicos em controles JavaFX.
 */
public class EstilosCSS extends Application {

    private Rectangle retangulo;
    private Circle circulo;

    @Override
    public void start(Stage primaryStage) {
        // Criar formas geométricas
        retangulo = new Rectangle(200, 100);
        retangulo.setFill(Color.LIGHTBLUE);
        retangulo.setStroke(Color.DARKBLUE);
        retangulo.setStrokeWidth(2);
        
        circulo = new Circle(50);
        circulo.setFill(Color.LIGHTCORAL);
        circulo.setStroke(Color.DARKRED);
        circulo.setStrokeWidth(2);
        
        // ColorPicker para mudar cores
        Label lblCorRetangulo = new Label("Cor do Retângulo:");
        ColorPicker colorPickerRetangulo = new ColorPicker(Color.LIGHTBLUE);
        colorPickerRetangulo.setOnAction(e -> {
            Color cor = colorPickerRetangulo.getValue();
            retangulo.setFill(cor);
        });
        
        Label lblCorCirculo = new Label("Cor do Círculo:");
        ColorPicker colorPickerCirculo = new ColorPicker(Color.LIGHTCORAL);
        colorPickerCirculo.setOnAction(e -> {
            Color cor = colorPickerCirculo.getValue();
            circulo.setFill(cor);
        });
        
        // Slider para controlar transparência
        Label lblTransparencia = new Label("Transparência:");
        Slider sliderTransparencia = new Slider(0, 1, 1);
        sliderTransparencia.setShowTickMarks(true);
        sliderTransparencia.setShowTickLabels(true);
        sliderTransparencia.setMajorTickUnit(0.25);
        
        sliderTransparencia.valueProperty().addListener((obs, oldVal, newVal) -> {
            double opacity = newVal.doubleValue();
            retangulo.setOpacity(opacity);
            circulo.setOpacity(opacity);
        });
        
        // Botões com diferentes estilos
        Button btnEstiloAzul = new Button("Estilo Azul");
        btnEstiloAzul.setStyle(
            "-fx-background-color: #4CAF50; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 14px; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 5px;"
        );
        
        Button btnEstiloVermelho = new Button("Estilo Vermelho");
        btnEstiloVermelho.setStyle(
            "-fx-background-color: #f44336; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 14px; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 5px;"
        );
        
        Button btnEstiloGradiente = new Button("Estilo Gradiente");
        btnEstiloGradiente.setStyle(
            "-fx-background-color: linear-gradient(to bottom, #ff7e5f, #feb47b); " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 14px; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 10px; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 5, 0.0, 0, 1);"
        );
        
        // Eventos para aplicar temas
        btnEstiloAzul.setOnAction(e -> aplicarTemaAzul());
        btnEstiloVermelho.setOnAction(e -> aplicarTemaVermelho());
        btnEstiloGradiente.setOnAction(e -> aplicarTemaGradiente());
        
        // Layout
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f5f5f5;");
        root.getChildren().addAll(
            new Label("Formas Geométricas:"),
            retangulo,
            circulo,
            lblCorRetangulo,
            colorPickerRetangulo,
            lblCorCirculo,
            colorPickerCirculo,
            lblTransparencia,
            sliderTransparencia,
            new Label("Temas da Aplicação:"),
            btnEstiloAzul,
            btnEstiloVermelho,
            btnEstiloGradiente
        );
        
        // Configurar cena e janela
        Scene scene = new Scene(root, 400, 600);
        primaryStage.setTitle("JavaFX - Estilos CSS");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void aplicarTemaAzul() {
        retangulo.setFill(Color.LIGHTBLUE);
        circulo.setFill(Color.NAVY);
    }
    
    private void aplicarTemaVermelho() {
        retangulo.setFill(Color.LIGHTCORAL);
        circulo.setFill(Color.DARKRED);
    }
    
    private void aplicarTemaGradiente() {
        retangulo.setFill(Color.PURPLE);
        circulo.setFill(Color.ORCHID);
    }

    public static void main(String[] args) {
        launch(args);
    }
}