package com.estudojavafx.avancados;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

/**
 * Exemplo de gráficos e charts em JavaFX
 * JavaFX charts and graphs example
 * 
 * Demonstra diferentes tipos de gráficos: linha, barra e pizza.
 */
public class GraficosECharts extends Application {

    @Override
    public void start(Stage primaryStage) {
        TabPane tabPane = new TabPane();
        
        // Tab 1: Gráfico de Linha
        Tab tabLinha = new Tab("Gráfico de Linha");
        tabLinha.setClosable(false);
        
        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Mês");
        yAxis.setLabel("Vendas (R$)");
        
        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Vendas Mensais 2024");
        
        XYChart.Series<Number, Number> series1 = new XYChart.Series<>();
        series1.setName("Produto A");
        series1.getData().add(new XYChart.Data<>(1, 2300));
        series1.getData().add(new XYChart.Data<>(2, 1400));
        series1.getData().add(new XYChart.Data<>(3, 2800));
        series1.getData().add(new XYChart.Data<>(4, 3200));
        series1.getData().add(new XYChart.Data<>(5, 2900));
        series1.getData().add(new XYChart.Data<>(6, 3800));
        
        XYChart.Series<Number, Number> series2 = new XYChart.Series<>();
        series2.setName("Produto B");
        series2.getData().add(new XYChart.Data<>(1, 1800));
        series2.getData().add(new XYChart.Data<>(2, 2200));
        series2.getData().add(new XYChart.Data<>(3, 1900));
        series2.getData().add(new XYChart.Data<>(4, 2600));
        series2.getData().add(new XYChart.Data<>(5, 3100));
        series2.getData().add(new XYChart.Data<>(6, 2700));
        
        lineChart.getData().addAll(series1, series2);
        tabLinha.setContent(lineChart);
        
        // Tab 2: Gráfico de Barras
        Tab tabBarra = new Tab("Gráfico de Barras");
        tabBarra.setClosable(false);
        
        CategoryAxis xAxisBar = new CategoryAxis();
        NumberAxis yAxisBar = new NumberAxis();
        xAxisBar.setLabel("Categoria");
        yAxisBar.setLabel("Quantidade");
        
        BarChart<String, Number> barChart = new BarChart<>(xAxisBar, yAxisBar);
        barChart.setTitle("Vendas por Categoria");
        
        XYChart.Series<String, Number> barSeries = new XYChart.Series<>();
        barSeries.setName("Q1 2024");
        barSeries.getData().add(new XYChart.Data<>("Eletrônicos", 120));
        barSeries.getData().add(new XYChart.Data<>("Roupas", 200));
        barSeries.getData().add(new XYChart.Data<>("Casa", 80));
        barSeries.getData().add(new XYChart.Data<>("Livros", 45));
        barSeries.getData().add(new XYChart.Data<>("Esportes", 90));
        
        barChart.getData().add(barSeries);
        tabBarra.setContent(barChart);
        
        // Tab 3: Gráfico de Pizza
        Tab tabPizza = new Tab("Gráfico de Pizza");
        tabPizza.setClosable(false);
        
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
            new PieChart.Data("Desktop", 45),
            new PieChart.Data("Mobile", 35),
            new PieChart.Data("Tablet", 15),
            new PieChart.Data("Outros", 5)
        );
        
        PieChart pieChart = new PieChart(pieChartData);
        pieChart.setTitle("Acesso por Dispositivo");
        
        tabPizza.setContent(pieChart);
        
        // Adicionar tabs ao TabPane
        tabPane.getTabs().addAll(tabLinha, tabBarra, tabPizza);
        
        // Configurar cena e janela
        Scene scene = new Scene(tabPane, 800, 600);
        primaryStage.setTitle("JavaFX - Gráficos e Charts");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}