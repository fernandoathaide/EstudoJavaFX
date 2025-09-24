package com.estudojavafx.exercicios;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/**
 * Exercício Prático: Calculadora
 * Practical Exercise: Calculator
 * 
 * Uma calculadora básica com as quatro operações fundamentais.
 * Demonstra uso de layouts, eventos e lógica de negócio.
 */
public class Calculadora extends Application {
    
    private TextField display;
    private double numero1 = 0;
    private String operador = "";
    private boolean novoNumero = true;

    @Override
    public void start(Stage primaryStage) {
        // Display da calculadora
        display = new TextField("0");
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 24px; -fx-font-family: 'Courier New';");
        display.setPrefHeight(60);
        
        // Grid para os botões
        GridPane gridBotoes = new GridPane();
        gridBotoes.setHgap(5);
        gridBotoes.setVgap(5);
        gridBotoes.setPadding(new Insets(10));
        
        // Criar botões numericos e operadores
        String[][] botoes = {
            {"C", "±", "%", "÷"},
            {"7", "8", "9", "×"},
            {"4", "5", "6", "−"},
            {"1", "2", "3", "+"},
            {"0", ".", "="}
        };
        
        for (int linha = 0; linha < botoes.length; linha++) {
            for (int coluna = 0; coluna < botoes[linha].length; coluna++) {
                Button btn = criarBotao(botoes[linha][coluna]);
                
                if (linha == 4 && coluna == 0) { // Botão 0
                    GridPane.setColumnSpan(btn, 2);
                    gridBotoes.add(btn, coluna, linha);
                } else if (linha == 4 && coluna == 2) { // Botão =
                    btn.setStyle("-fx-background-color: #ff9500; -fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
                    gridBotoes.add(btn, coluna, linha);
                } else {
                    gridBotoes.add(btn, coluna, linha);
                }
            }
        }
        
        // Layout principal
        BorderPane root = new BorderPane();
        root.setTop(display);
        root.setCenter(gridBotoes);
        root.setStyle("-fx-background-color: #2c3e50;");
        
        // Configurar cena e janela
        Scene scene = new Scene(root, 300, 400);
        primaryStage.setTitle("Calculadora JavaFX");
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private Button criarBotao(String texto) {
        Button btn = new Button(texto);
        btn.setPrefSize(65, 65);
        btn.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Definir cores baseadas no tipo do botão
        if (texto.matches("[0-9]")) {
            // Botões numéricos - cinza escuro
            btn.setStyle("-fx-background-color: #505050; -fx-text-fill: white; -fx-font-size: 20px;");
        } else if (texto.matches("[÷×−+]")) {
            // Botões de operação - laranja
            btn.setStyle("-fx-background-color: #ff9500; -fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
        } else {
            // Botões de função - cinza claro
            btn.setStyle("-fx-background-color: #a6a6a6; -fx-text-fill: black; -fx-font-size: 18px; -fx-font-weight: bold;");
        }
        
        // Adicionar evento de clique
        btn.setOnAction(e -> processarBotao(texto));
        
        return btn;
    }
    
    private void processarBotao(String valor) {
        switch (valor) {
            case "C":
                limpar();
                break;
            case "±":
                alternarSinal();
                break;
            case "%":
                calcularPorcentagem();
                break;
            case ".":
                adicionarPonto();
                break;
            case "=":
                calcular();
                break;
            case "÷":
            case "×":
            case "−":
            case "+":
                definirOperador(valor);
                break;
            default:
                if (valor.matches("[0-9]")) {
                    adicionarNumero(valor);
                }
                break;
        }
    }
    
    private void adicionarNumero(String numero) {
        if (novoNumero) {
            display.setText(numero);
            novoNumero = false;
        } else {
            String textoAtual = display.getText();
            if (!textoAtual.equals("0")) {
                display.setText(textoAtual + numero);
            } else {
                display.setText(numero);
            }
        }
    }
    
    private void definirOperador(String op) {
        numero1 = Double.parseDouble(display.getText());
        operador = op;
        novoNumero = true;
    }
    
    private void calcular() {
        if (!operador.isEmpty()) {
            double numero2 = Double.parseDouble(display.getText());
            double resultado = 0;
            
            switch (operador) {
                case "+":
                    resultado = numero1 + numero2;
                    break;
                case "−":
                    resultado = numero1 - numero2;
                    break;
                case "×":
                    resultado = numero1 * numero2;
                    break;
                case "÷":
                    if (numero2 != 0) {
                        resultado = numero1 / numero2;
                    } else {
                        display.setText("Erro");
                        return;
                    }
                    break;
            }
            
            // Formatar resultado
            if (resultado == (long) resultado) {
                display.setText(String.valueOf((long) resultado));
            } else {
                display.setText(String.valueOf(resultado));
            }
            
            operador = "";
            novoNumero = true;
        }
    }
    
    private void limpar() {
        display.setText("0");
        numero1 = 0;
        operador = "";
        novoNumero = true;
    }
    
    private void alternarSinal() {
        double valor = Double.parseDouble(display.getText());
        valor *= -1;
        if (valor == (long) valor) {
            display.setText(String.valueOf((long) valor));
        } else {
            display.setText(String.valueOf(valor));
        }
    }
    
    private void calcularPorcentagem() {
        double valor = Double.parseDouble(display.getText());
        valor /= 100;
        display.setText(String.valueOf(valor));
    }
    
    private void adicionarPonto() {
        String textoAtual = display.getText();
        if (!textoAtual.contains(".")) {
            display.setText(textoAtual + ".");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}