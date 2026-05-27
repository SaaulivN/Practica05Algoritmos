package com.example;

import java.util.Comparator;
import java.util.function.ToIntFunction;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainView extends Application {

    private Videojuego[] datosOriginales = new Videojuego[0];
    private TableView<Videojuego> tabla;
    private BarChart<String, Number> barChart;

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #1e1e1e; -fx-font-family: 'Segoe UI', Helvetica, Arial, sans-serif;");

        Label lblTitulo = new Label("Dashboard de Rendimiento Algorítmico");
        lblTitulo.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #ffffff; -fx-padding: 10 0 10 0;");

        Button btnCargar = new Button("Cargar Dataset");
        estilizarBotonSecundario(btnCargar);

        ComboBox<String> cbColumnas = new ComboBox<>();
        cbColumnas.getItems().addAll(
            "Title", "Release Date", "Team", "Rating", 
            "Times Listed", "Number of Reviews", "Genres", "Summary", "Reviews"
        );
        cbColumnas.setValue("Rating");
        cbColumnas.setStyle("-fx-background-color: #333333; -fx-border-color: #555555; -fx-border-radius: 3; -fx-text-fill: white; -fx-base: #333333;");
        
        Button btnEjecutar = new Button("Ejecutar Pruebas");
        estilizarBotonPrincipal(btnEjecutar);

        Label lblColumna = new Label("Columna a ordenar:");
        lblColumna.setStyle("-fx-text-fill: #cccccc; -fx-font-size: 14px;");

        HBox controles = new HBox(20, btnCargar, lblColumna, cbColumnas, btnEjecutar);
        controles.setAlignment(Pos.CENTER);
        controles.setPadding(new Insets(15));
        controles.setStyle("-fx-background-color: #252526; -fx-border-color: #333333; -fx-border-width: 1 0 1 0;");

        VBox topContainer = new VBox(10, lblTitulo, controles);
        topContainer.setAlignment(Pos.CENTER);
        topContainer.setPadding(new Insets(20, 0, 0, 0));
        
        root.setTop(topContainer);

        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Algoritmo");
        xAxis.setStyle("-fx-tick-label-fill: #cccccc;");
        
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Tiempo (Nanosegundos)");
        yAxis.setStyle("-fx-tick-label-fill: #cccccc;");
        
        barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Comparativa de Tiempos de Ordenamiento");
        barChart.setStyle("-fx-padding: 20px; -fx-background-color: #1e1e1e;");
        barChart.lookup(".chart-title").setStyle("-fx-text-fill: #ffffff; -fx-font-size: 18px;");
        barChart.lookup(".chart-plot-background").setStyle("-fx-background-color: #252526;");
        barChart.setAnimated(false); 
        root.setCenter(barChart);

        tabla = new TableView<>();
        configurarTabla();
        root.setBottom(tabla);

        btnCargar.setOnAction(e -> {
            datosOriginales = CSVReader.leerCSV("games.csv");
            ObservableList<Videojuego> dataList = FXCollections.observableArrayList(datosOriginales);
            tabla.setItems(dataList);
            System.out.println("Cargados " + datosOriginales.length + " registros.");

            if (datosOriginales == null || datosOriginales.length == 0) {
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Archivo no encontrado");
                alerta.setHeaderText("No se encontraron registros");
                alerta.setContentText("Asegúrate de que games.csv esté en la carpeta del proyecto.");
                alerta.showAndWait();
            }
        });

        btnEjecutar.setOnAction(e -> ejecutarPruebas(cbColumnas.getValue()));

        Scene scene = new Scene(root, 1100, 750);
        primaryStage.setTitle("Práctica 05 - Ordenamientos");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void estilizarBotonSecundario(Button btn) {
        String estiloNormal = "-fx-background-color: #333333; -fx-text-fill: white; -fx-border-color: #555555; -fx-border-radius: 5; -fx-padding: 10 20; -fx-font-weight: bold; -fx-cursor: hand;";
        String estiloHover = "-fx-background-color: #444444; -fx-text-fill: white; -fx-border-color: #555555; -fx-border-radius: 5; -fx-padding: 10 20; -fx-font-weight: bold; -fx-cursor: hand;";
        btn.setStyle(estiloNormal);
        btn.setOnMouseEntered(e -> btn.setStyle(estiloHover));
        btn.setOnMouseExited(e -> btn.setStyle(estiloNormal));
    }

    private void estilizarBotonPrincipal(Button btn) {
        String estiloNormal = "-fx-background-color: #0e639c; -fx-text-fill: white; -fx-background-radius: 5; -fx-padding: 10 20; -fx-font-weight: bold; -fx-cursor: hand;";
        String estiloHover = "-fx-background-color: #1177bb; -fx-text-fill: white; -fx-background-radius: 5; -fx-padding: 10 20; -fx-font-weight: bold; -fx-cursor: hand;";
        btn.setStyle(estiloNormal);
        btn.setOnMouseEntered(e -> btn.setStyle(estiloHover));
        btn.setOnMouseExited(e -> btn.setStyle(estiloNormal));
    }

    @SuppressWarnings("unchecked")
    private void configurarTabla() {
        // Estilo base oscuro para la tabla
        tabla.setStyle("-fx-base: #1e1e1e; -fx-control-inner-background: #1e1e1e; -fx-background-color: #1e1e1e; -fx-table-cell-border-color: #333333; -fx-padding: 5;");

        TableColumn<Videojuego, String> colTitulo = new TableColumn<>("Title");
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colTitulo.setPrefWidth(200);

        TableColumn<Videojuego, String> colRelease = new TableColumn<>("Release Date");
        colRelease.setCellValueFactory(new PropertyValueFactory<>("releaseDate"));

        TableColumn<Videojuego, String> colTeam = new TableColumn<>("Team");
        colTeam.setCellValueFactory(new PropertyValueFactory<>("team"));

        TableColumn<Videojuego, Double> colRating = new TableColumn<>("Rating");
        colRating.setCellValueFactory(new PropertyValueFactory<>("rating"));

        TableColumn<Videojuego, String> colTimesListed = new TableColumn<>("Times Listed");
        colTimesListed.setCellValueFactory(new PropertyValueFactory<>("timesListed"));

        TableColumn<Videojuego, Integer> colNumReviews = new TableColumn<>("Number of Reviews");
        colNumReviews.setCellValueFactory(new PropertyValueFactory<>("reviews"));

        TableColumn<Videojuego, String> colGenres = new TableColumn<>("Genres");
        colGenres.setCellValueFactory(new PropertyValueFactory<>("genres"));

        TableColumn<Videojuego, String> colSummary = new TableColumn<>("Summary");
        colSummary.setCellValueFactory(new PropertyValueFactory<>("summary"));
        colSummary.setPrefWidth(300);

        TableColumn<Videojuego, String> colUserReviews = new TableColumn<>("Reviews");
        colUserReviews.setCellValueFactory(new PropertyValueFactory<>("userReviews"));

        tabla.getColumns().addAll(colTitulo, colRelease, colTeam, colRating, colTimesListed,
                colNumReviews, colGenres, colSummary, colUserReviews);
        tabla.setPrefHeight(250);
    }

    private void ejecutarPruebas(String columnaSeleccionada) {
        if (datosOriginales == null || datosOriginales.length == 0) {
            return;
        }

        Comparator<Videojuego> comparador = obtenerComparador(columnaSeleccionada);

        ToIntFunction<Videojuego> keyExtractor;
        switch (columnaSeleccionada) {
            case "Rating": keyExtractor = v -> (int) (v.getRating() * 100); break;
            case "Number of Reviews": keyExtractor = Videojuego::getReviews; break;
            case "Reviews": keyExtractor = v -> 0; break;
            case "Times Listed": keyExtractor = v -> parseTimesListed(v.getTimesListed()); break;
            default: keyExtractor = v -> 0; break;
        }

        barChart.getData().clear();

        long tiempoSelection = SortTimer.medirSelectionSort(datosOriginales, comparador);
        long tiempoShell = SortTimer.medirShellSort(datosOriginales, comparador);
        long tiempoMerge = SortTimer.medirMergeSort(datosOriginales, comparador);
        long tiempoQuick = SortTimer.medirQuickSort(datosOriginales, comparador);
        boolean radixApplicable = columnaSeleccionada.equals("Rating") || columnaSeleccionada.equals("Number of Reviews")
            || columnaSeleccionada.equals("Times Listed");
        long tiempoRadix = radixApplicable ? SortTimer.medirRadixSort(datosOriginales, keyExtractor) : -1L;
        long tiempoArraysSort = SortTimer.medirArraysSort(datosOriginales, comparador);
        long tiempoArraysParallel = SortTimer.medirArraysParallelSort(datosOriginales, comparador);

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Ordenando por: " + columnaSeleccionada + " (N=" + datosOriginales.length + ")");

        serie.getData().add(new XYChart.Data<>("Selection Sort", tiempoSelection));
        serie.getData().add(new XYChart.Data<>("Shell Sort", tiempoShell));
        serie.getData().add(new XYChart.Data<>("Merge Sort", tiempoMerge));
        serie.getData().add(new XYChart.Data<>("Quick Sort", tiempoQuick));
        if (radixApplicable) {
            serie.getData().add(new XYChart.Data<>("Radix Sort", tiempoRadix));
        }
        serie.getData().add(new XYChart.Data<>("Arrays.sort", tiempoArraysSort));
        serie.getData().add(new XYChart.Data<>("Arrays.parallelSort", tiempoArraysParallel));

        barChart.getData().add(serie);

        String[] colores = {"#e06c75", "#98c379", "#61afef", "#c678dd", "#56b6c2", "#d19a66", "#e5c07b"};
        int i = 0;
        for (XYChart.Data<String, Number> data : serie.getData()) {
            Node bar = data.getNode();
            if (bar != null) {
                bar.setStyle("-fx-bar-fill: " + colores[i % colores.length] + ";");
            }
            i++;
        }
    }

    private Comparator<Videojuego> obtenerComparador(String criterio) {
        switch (criterio) {
            case "Title": return Comparator.comparing(Videojuego::getTitulo, String.CASE_INSENSITIVE_ORDER);
            case "Release Date": return Comparator.comparing(Videojuego::getReleaseDate, String.CASE_INSENSITIVE_ORDER);
            case "Team": return Comparator.comparing(Videojuego::getTeam, String.CASE_INSENSITIVE_ORDER);
            case "Rating": return Comparator.comparingDouble(Videojuego::getRating);
            case "Times Listed": return Comparator.comparingInt(v -> parseTimesListed(v.getTimesListed()));
            case "Number of Reviews": return Comparator.comparingInt(Videojuego::getReviews);
            case "Genres": return Comparator.comparing(Videojuego::getGenres, String.CASE_INSENSITIVE_ORDER);
            case "Summary": return Comparator.comparing(Videojuego::getSummary, String.CASE_INSENSITIVE_ORDER);
            case "Reviews": return Comparator.comparing(Videojuego::getUserReviews, String.CASE_INSENSITIVE_ORDER);
            default: return Comparator.comparing(Videojuego::getTitulo, String.CASE_INSENSITIVE_ORDER);
        }
    }

    private static int parseTimesListed(String valor) {
        if (valor == null) return 0;
        String v = valor.replaceAll("\"", "").trim().toUpperCase();
        if (v.isEmpty()) return 0;
        try {
            if (v.endsWith("K")) {
                double num = Double.parseDouble(v.substring(0, v.length() - 1));
                return (int) (num * 1000);
            }
            return (int) Double.parseDouble(v.replaceAll("[^0-9.-]", ""));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}