package com.estudojavafx.exercicios;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Exercício Prático: Lista de Tarefas (To-Do List)
 * Practical Exercise: To-Do List
 * 
 * Um gerenciador de tarefas simples com funcionalidades de:
 * - Adicionar tarefas
 * - Marcar como concluída
 * - Remover tarefas
 * - Filtrar tarefas
 */
public class ListaTarefas extends Application {
    
    public static class Tarefa {
        private String descricao;
        private boolean concluida;
        
        public Tarefa(String descricao) {
            this.descricao = descricao;
            this.concluida = false;
        }
        
        public String getDescricao() { return descricao; }
        public boolean isConcluida() { return concluida; }
        public void setConcluida(boolean concluida) { this.concluida = concluida; }
        
        @Override
        public String toString() {
            return (concluida ? "✓ " : "○ ") + descricao;
        }
    }
    
    private ObservableList<Tarefa> todasTarefas;
    private ObservableList<Tarefa> tarefasFiltradas;
    private ListView<Tarefa> listView;
    private TextField campoNovaTarefa;

    @Override
    public void start(Stage primaryStage) {
        // Inicializar listas
        todasTarefas = FXCollections.observableArrayList();
        tarefasFiltradas = FXCollections.observableArrayList();
        
        // Adicionar algumas tarefas iniciais
        todasTarefas.addAll(
            new Tarefa("Estudar JavaFX"),
            new Tarefa("Fazer exercícios de programação"),
            new Tarefa("Ler documentação do Oracle")
        );
        atualizarLista();
        
        // Campo para nova tarefa
        campoNovaTarefa = new TextField();
        campoNovaTarefa.setPromptText("Digite uma nova tarefa...");
        campoNovaTarefa.setPrefWidth(300);
        
        Button btnAdicionar = new Button("Adicionar");
        btnAdicionar.setOnAction(e -> adicionarTarefa());
        
        // Permitir adicionar tarefa pressionando Enter
        campoNovaTarefa.setOnAction(e -> adicionarTarefa());
        
        // ListView para exibir tarefas
        listView = new ListView<>(tarefasFiltradas);
        listView.setPrefHeight(300);
        
        // Botões de ação
        Button btnConcluir = new Button("Marcar Concluída");
        btnConcluir.setOnAction(e -> marcarConcluida());
        
        Button btnRemover = new Button("Remover");
        btnRemover.setOnAction(e -> removerTarefa());
        
        Button btnLimparConcluidas = new Button("Limpar Concluídas");
        btnLimparConcluidas.setOnAction(e -> limparTarefasConcluidas());
        
        // Filtros
        CheckBox chkMostrarConcluidas = new CheckBox("Mostrar tarefas concluídas");
        chkMostrarConcluidas.setSelected(true);
        chkMostrarConcluidas.setOnAction(e -> atualizarLista());
        
        // Estatísticas
        Label lblEstatisticas = new Label();
        atualizarEstatisticas(lblEstatisticas);
        
        // Layout superior - entrada de nova tarefa
        HBox topBox = new HBox(10);
        topBox.setPadding(new Insets(10));
        topBox.getChildren().addAll(campoNovaTarefa, btnAdicionar);
        
        // Layout central - lista de tarefas
        VBox centerBox = new VBox(10);
        centerBox.setPadding(new Insets(10));
        centerBox.getChildren().addAll(
            new Label("Suas Tarefas:"),
            listView,
            chkMostrarConcluidas
        );
        
        // Layout inferior - botões de ação
        HBox bottomBox = new HBox(10);
        bottomBox.setPadding(new Insets(10));
        bottomBox.getChildren().addAll(btnConcluir, btnRemover, btnLimparConcluidas);
        
        // Layout da direita - estatísticas
        VBox rightBox = new VBox(10);
        rightBox.setPadding(new Insets(10));
        rightBox.getChildren().addAll(
            new Label("Estatísticas:"),
            lblEstatisticas
        );
        
        // Layout principal
        BorderPane root = new BorderPane();
        root.setTop(topBox);
        root.setCenter(centerBox);
        root.setBottom(bottomBox);
        root.setRight(rightBox);
        
        // Atualizar estatísticas quando a lista mudar
        todasTarefas.addListener((javafx.collections.ListChangeListener<Tarefa>) c -> {
            atualizarEstatisticas(lblEstatisticas);
            atualizarLista();
        });
        
        // Configurar cena e janela
        Scene scene = new Scene(root, 700, 500);
        primaryStage.setTitle("Lista de Tarefas - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void adicionarTarefa() {
        String descricao = campoNovaTarefa.getText().trim();
        if (!descricao.isEmpty()) {
            todasTarefas.add(new Tarefa(descricao));
            campoNovaTarefa.clear();
        } else {
            mostrarAlerta("Erro", "Por favor, digite uma descrição para a tarefa.");
        }
    }
    
    private void marcarConcluida() {
        Tarefa tarefaSelecionada = listView.getSelectionModel().getSelectedItem();
        if (tarefaSelecionada != null) {
            tarefaSelecionada.setConcluida(!tarefaSelecionada.isConcluida());
            listView.refresh();
        } else {
            mostrarAlerta("Aviso", "Selecione uma tarefa para marcar como concluída.");
        }
    }
    
    private void removerTarefa() {
        Tarefa tarefaSelecionada = listView.getSelectionModel().getSelectedItem();
        if (tarefaSelecionada != null) {
            todasTarefas.remove(tarefaSelecionada);
        } else {
            mostrarAlerta("Aviso", "Selecione uma tarefa para remover.");
        }
    }
    
    private void limparTarefasConcluidas() {
        todasTarefas.removeIf(Tarefa::isConcluida);
    }
    
    private void atualizarLista() {
        tarefasFiltradas.clear();
        boolean mostrarConcluidas = true; // Simplificado para este exemplo
        
        for (Tarefa tarefa : todasTarefas) {
            if (mostrarConcluidas || !tarefa.isConcluida()) {
                tarefasFiltradas.add(tarefa);
            }
        }
    }
    
    private void atualizarEstatisticas(Label lblEstatisticas) {
        int total = todasTarefas.size();
        long concluidas = todasTarefas.stream().mapToLong(t -> t.isConcluida() ? 1 : 0).sum();
        int pendentes = (int) (total - concluidas);
        
        String stats = String.format(
            "Total: %d\nConcluídas: %d\nPendentes: %d\n\nProgresso: %.1f%%",
            total, concluidas, pendentes, 
            total > 0 ? (concluidas * 100.0 / total) : 0
        );
        
        lblEstatisticas.setText(stats);
    }
    
    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}