package com.example.gameoflife;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Simplified Game of Life without module system for easier setup
 */
public class SimpleGameOfLifeApp extends Application {

    private static final int CANVAS_WIDTH = 800;
    private static final int CANVAS_HEIGHT = 600;
    private static final int DEFAULT_CELL_SIZE = 8;
    
    private Canvas canvas;
    private GraphicsContext gc;
    private GameOfLife gameOfLife;
    private Timeline timeline;
    
    // UI Controls
    private Button playPauseButton;
    private Button stepButton;
    private Button clearButton;
    private Button randomButton;
    private Slider speedSlider;
    private Slider cellSizeSlider;
    private Label generationLabel;
    private Label populationLabel;
    private ColorPicker aliveColorPicker;
    private ColorPicker deadColorPicker;
    private ComboBox<String> patternComboBox;
    
    private boolean isDragging = false;
    private boolean isDrawing = true;
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Conway's Game of Life - Simple Edition");
        
        initializeGameOfLife();
        
        VBox root = new VBox(10);
        root.getChildren().addAll(createControlPanel(), canvas);
        
        setupEventHandlers();
        root.setPadding(new Insets(10));
        root.setStyle("-fx-background-color: #2b2b2b;");
        
        Scene scene = new Scene(root, CANVAS_WIDTH + 20, CANVAS_HEIGHT + 200);
        
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
        
        // Initial render
        render();
        
        System.out.println("Conway's Game of Life Started Successfully!");
        System.out.println("Click and drag to draw patterns, then press Play!");
    }
    
    private void initializeGameOfLife() {
        int cols = CANVAS_WIDTH / DEFAULT_CELL_SIZE;
        int rows = CANVAS_HEIGHT / DEFAULT_CELL_SIZE;
        gameOfLife = new GameOfLife(rows, cols);
        
        canvas = new Canvas(CANVAS_WIDTH, CANVAS_HEIGHT);
        gc = canvas.getGraphicsContext2D();
    }
    
    private VBox createControlPanel() {
        VBox controlPanel = new VBox(10);
        controlPanel.setPadding(new Insets(15));
        controlPanel.setStyle("-fx-background-color: #3c3c3c; -fx-background-radius: 10;");
        
        // Main control buttons
        HBox mainControls = new HBox(10);
        playPauseButton = new Button("Play");
        playPauseButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
        stepButton = new Button("Step");
        stepButton.setStyle("-fx-background-color: #555555; -fx-text-fill: white;");
        clearButton = new Button("Clear");
        clearButton.setStyle("-fx-background-color: #555555; -fx-text-fill: white;");
        randomButton = new Button("Random");
        randomButton.setStyle("-fx-background-color: #555555; -fx-text-fill: white;");
        
        mainControls.getChildren().addAll(playPauseButton, stepButton, clearButton, randomButton);
        
        // Speed and size controls
        HBox sliderControls = new HBox(20);
        
        VBox speedControl = new VBox(5);
        Label speedLabel = new Label("Speed:");
        speedLabel.setStyle("-fx-text-fill: white;");
        speedSlider = new Slider(1, 20, 5);
        speedSlider.setStyle("-fx-pref-width: 150;");
        speedControl.getChildren().addAll(speedLabel, speedSlider);
        
        VBox sizeControl = new VBox(5);
        Label sizeLabel = new Label("Cell Size:");
        sizeLabel.setStyle("-fx-text-fill: white;");
        cellSizeSlider = new Slider(4, 20, DEFAULT_CELL_SIZE);
        cellSizeSlider.setStyle("-fx-pref-width: 150;");
        sizeControl.getChildren().addAll(sizeLabel, cellSizeSlider);
        
        sliderControls.getChildren().addAll(speedControl, sizeControl);
        
        // Pattern selection
        HBox patternControl = new HBox(10);
        patternControl.setAlignment(Pos.CENTER_LEFT);
        Label patternLabel = new Label("Patterns:");
        patternLabel.setStyle("-fx-text-fill: white;");
        patternComboBox = new ComboBox<>();
        patternComboBox.setStyle("-fx-background-color: #555555; -fx-text-fill: white;");
        patternControl.getChildren().addAll(patternLabel, patternComboBox);
        setupPatternComboBox();
        
        // Color controls
        HBox colorControls = new HBox(15);
        colorControls.setAlignment(Pos.CENTER_LEFT);
        
        VBox aliveColorControl = new VBox(5);
        Label aliveLabel = new Label("Alive Color:");
        aliveLabel.setStyle("-fx-text-fill: white;");
        aliveColorPicker = new ColorPicker(Color.LIGHTGREEN);
        aliveColorControl.getChildren().addAll(aliveLabel, aliveColorPicker);
        
        VBox deadColorControl = new VBox(5);
        Label deadLabel = new Label("Dead Color:");
        deadLabel.setStyle("-fx-text-fill: white;");
        deadColorPicker = new ColorPicker(Color.BLACK);
        deadColorControl.getChildren().addAll(deadLabel, deadColorPicker);
        
        colorControls.getChildren().addAll(aliveColorControl, deadColorControl);
        
        // Status labels
        HBox statusLabels = new HBox(20);
        statusLabels.setAlignment(Pos.CENTER_LEFT);
        generationLabel = new Label("Generation: 0");
        generationLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        populationLabel = new Label("Population: 0");
        populationLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        statusLabels.getChildren().addAll(generationLabel, populationLabel);
        
        controlPanel.getChildren().addAll(
            mainControls,
            sliderControls,
            patternControl,
            colorControls,
            statusLabels
        );
        
        return controlPanel;
    }
    
    private void setupPatternComboBox() {
        patternComboBox.getItems().addAll(
            "Custom",
            "Glider",
            "Lightweight Spaceship", 
            "Pulsar",
            "Beacon",
            "Toad",
            "Blinker"
        );
        patternComboBox.setValue("Custom");
        
        patternComboBox.setOnAction(e -> {
            String selected = patternComboBox.getValue();
            if (!"Custom".equals(selected)) {
                insertPattern(selected);
            }
        });
    }
    
    private void setupEventHandlers() {
        playPauseButton.setOnAction(e -> togglePlayPause());
        stepButton.setOnAction(e -> step());
        clearButton.setOnAction(e -> clear());
        randomButton.setOnAction(e -> randomize());
        
        speedSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (timeline != null) {
                timeline.setRate(newVal.doubleValue());
            }
        });
        
        cellSizeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            resizeGrid(newVal.intValue());
        });
        
        // Color change listeners
        aliveColorPicker.setOnAction(e -> render());
        deadColorPicker.setOnAction(e -> render());
        
        // Canvas mouse events
        canvas.setOnMousePressed(this::handleMousePressed);
        canvas.setOnMouseDragged(this::handleMouseDragged);
        canvas.setOnMouseReleased(this::handleMouseReleased);
    }
    
    private void handleMousePressed(MouseEvent e) {
        isDragging = true;
        int cellSize = (int) cellSizeSlider.getValue();
        int col = (int) (e.getX() / cellSize);
        int row = (int) (e.getY() / cellSize);
        
        if (gameOfLife.isValidPosition(row, col)) {
            isDrawing = !gameOfLife.isAlive(row, col);
            gameOfLife.setCell(row, col, isDrawing);
            render();
            updateStatusLabels();
        }
    }
    
    private void handleMouseDragged(MouseEvent e) {
        if (isDragging) {
            int cellSize = (int) cellSizeSlider.getValue();
            int col = (int) (e.getX() / cellSize);
            int row = (int) (e.getY() / cellSize);
            
            if (gameOfLife.isValidPosition(row, col)) {
                gameOfLife.setCell(row, col, isDrawing);
                render();
                updateStatusLabels();
            }
        }
    }
    
    private void handleMouseReleased(MouseEvent e) {
        isDragging = false;
    }
    
    private void togglePlayPause() {
        if (timeline == null) {
            timeline = new Timeline(new KeyFrame(Duration.millis(200), e -> {
                gameOfLife.nextGeneration();
                render();
                updateStatusLabels();
            }));
            timeline.setCycleCount(Animation.INDEFINITE);
            timeline.setRate(speedSlider.getValue());
        }
        
        if (timeline.getStatus() == Animation.Status.RUNNING) {
            timeline.pause();
            playPauseButton.setText("Play");
        } else {
            timeline.play();
            playPauseButton.setText("Pause");
        }
    }
    
    private void step() {
        gameOfLife.nextGeneration();
        render();
        updateStatusLabels();
    }
    
    private void clear() {
        if (timeline != null && timeline.getStatus() == Animation.Status.RUNNING) {
            timeline.pause();
            playPauseButton.setText("Play");
        }
        gameOfLife.clear();
        render();
        updateStatusLabels();
    }
    
    private void randomize() {
        if (timeline != null && timeline.getStatus() == Animation.Status.RUNNING) {
            timeline.pause();
            playPauseButton.setText("Play");
        }
        gameOfLife.randomize(0.25);
        render();
        updateStatusLabels();
    }
    
    private void resizeGrid(int newCellSize) {
        int newCols = CANVAS_WIDTH / newCellSize;
        int newRows = CANVAS_HEIGHT / newCellSize;
        gameOfLife.resize(newRows, newCols);
        render();
        updateStatusLabels();
    }
    
    private void insertPattern(String patternName) {
        clear();
        gameOfLife.insertPattern(patternName, gameOfLife.getRows() / 2, gameOfLife.getCols() / 2);
        render();
        updateStatusLabels();
    }
    
    private void render() {
        int cellSize = (int) cellSizeSlider.getValue();
        
        // Clear canvas
        gc.setFill(deadColorPicker.getValue());
        gc.fillRect(0, 0, CANVAS_WIDTH, CANVAS_HEIGHT);
        
        // Draw cells
        gc.setFill(aliveColorPicker.getValue());
        for (int row = 0; row < gameOfLife.getRows(); row++) {
            for (int col = 0; col < gameOfLife.getCols(); col++) {
                if (gameOfLife.isAlive(row, col)) {
                    double x = col * cellSize;
                    double y = row * cellSize;
                    gc.fillRect(x, y, cellSize, cellSize);
                }
            }
        }
        
        // Draw grid
        gc.setStroke(Color.GRAY);
        gc.setLineWidth(0.5);
        
        for (int i = 0; i <= gameOfLife.getCols(); i++) {
            gc.strokeLine(i * cellSize, 0, i * cellSize, CANVAS_HEIGHT);
        }
        for (int i = 0; i <= gameOfLife.getRows(); i++) {
            gc.strokeLine(0, i * cellSize, CANVAS_WIDTH, i * cellSize);
        }
    }
    
    private void updateStatusLabels() {
        generationLabel.setText("Generation: " + gameOfLife.getGeneration());
        populationLabel.setText("Population: " + gameOfLife.getPopulation());
    }
    
    public static void main(String[] args) {
        launch(args);
    }
} 