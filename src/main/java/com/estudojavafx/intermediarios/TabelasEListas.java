package com.estudojavafx.intermediarios;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Exemplo de ListView e TableView
 * ListView and TableView example
 * 
 * Demonstra o uso de listas e tabelas com dados dinâmicos.
 */
public class TabelasEListas extends Application {

    public static class Pessoa {
        private String nome;
        private String email;
        private int idade;
        
        public Pessoa(String nome, String email, int idade) {
            this.nome = nome;
            this.email = email;
            this.idade = idade;
        }
        
        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public int getIdade() { return idade; }
        public void setIdade(int idade) { this.idade = idade; }
    }

    @Override
    public void start(Stage primaryStage) {
        // ListView simples
        ListView<String> listaTarefas = new ListView<>();
        ObservableList<String> tarefas = FXCollections.observableArrayList(
            "Estudar JavaFX",
            "Praticar layouts",
            "Criar exercícios",
            "Testar aplicações"
        );
        listaTarefas.setItems(tarefas);
        
        // Controles para adicionar tarefas
        TextField txtNovaTarefa = new TextField();
        txtNovaTarefa.setPromptText("Nova tarefa...");
        Button btnAdicionar = new Button("Adicionar");
        Button btnRemover = new Button("Remover Selecionado");
        
        btnAdicionar.setOnAction(e -> {
            String novaTarefa = txtNovaTarefa.getText().trim();
            if (!novaTarefa.isEmpty()) {
                tarefas.add(novaTarefa);
                txtNovaTarefa.clear();
            }
        });
        
        btnRemover.setOnAction(e -> {
            String itemSelecionado = listaTarefas.getSelectionModel().getSelectedItem();
            if (itemSelecionado != null) {
                tarefas.remove(itemSelecionado);
            }
        });
        
        // TableView com dados de pessoas
        TableView<Pessoa> tabelaPessoas = new TableView<>();
        
        TableColumn<Pessoa, String> colunaNome = new TableColumn<>("Nome");
        colunaNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colunaNome.setPrefWidth(150);
        
        TableColumn<Pessoa, String> colunaEmail = new TableColumn<>("Email");
        colunaEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colunaEmail.setPrefWidth(200);
        
        TableColumn<Pessoa, Integer> colunaIdade = new TableColumn<>("Idade");
        colunaIdade.setCellValueFactory(new PropertyValueFactory<>("idade"));
        colunaIdade.setPrefWidth(80);
        
        tabelaPessoas.getColumns().addAll(colunaNome, colunaEmail, colunaIdade);
        
        // Dados iniciais da tabela
        ObservableList<Pessoa> pessoas = FXCollections.observableArrayList(
            new Pessoa("João Silva", "joao@email.com", 30),
            new Pessoa("Maria Santos", "maria@email.com", 25),
            new Pessoa("Pedro Oliveira", "pedro@email.com", 35)
        );
        tabelaPessoas.setItems(pessoas);
        
        // Layout da esquerda - ListView
        VBox leftPanel = new VBox(10);
        leftPanel.setPadding(new Insets(10));
        leftPanel.getChildren().addAll(
            new Label("Lista de Tarefas:"),
            listaTarefas,
            txtNovaTarefa,
            new HBox(10, btnAdicionar, btnRemover)
        );
        
        // Layout da direita - TableView
        VBox rightPanel = new VBox(10);
        rightPanel.setPadding(new Insets(10));
        rightPanel.getChildren().addAll(
            new Label("Tabela de Pessoas:"),
            tabelaPessoas
        );
        
        // Layout principal
        HBox root = new HBox(20, leftPanel, rightPanel);
        root.setPadding(new Insets(10));
        
        // Configurar cena e janela
        Scene scene = new Scene(root, 700, 400);
        primaryStage.setTitle("JavaFX - Tabelas e Listas");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}