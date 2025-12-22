package hust.soict.dsai.javafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Painter extends Application {

    private final Pane drawPane = new Pane();
    private final ColorPicker colorPicker = new ColorPicker(Color.BLACK);
    private final Slider sizeSlider = new Slider(1, 30, 6);

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        HBox toolbar = new HBox(10);
        toolbar.setPadding(new Insets(10));

        sizeSlider.setShowTickLabels(true);
        sizeSlider.setShowTickMarks(true);
        sizeSlider.setMajorTickUnit(5);
        sizeSlider.setMinorTickCount(4);

        Button btnClear = new Button("Clear");
        btnClear.setOnAction(e -> drawPane.getChildren().clear());

        toolbar.getChildren().addAll(
                new Label("Color:"), colorPicker,
                new Label("Brush size:"), sizeSlider,
                btnClear
        );

        // Drawing area
        drawPane.setStyle("-fx-background-color: white;");
        drawPane.addEventHandler(MouseEvent.MOUSE_PRESSED, this::drawDot);
        drawPane.addEventHandler(MouseEvent.MOUSE_DRAGGED, this::drawDot);

        root.setTop(toolbar);
        root.setCenter(drawPane);

        Scene scene = new Scene(root, 900, 600);
        primaryStage.setTitle("JavaFX Painter");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void drawDot(MouseEvent e) {
        double r = sizeSlider.getValue();
        Circle dot = new Circle(e.getX(), e.getY(), r);
        dot.setFill(colorPicker.getValue());
        dot.setStroke(Color.TRANSPARENT);
        drawPane.getChildren().add(dot);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
