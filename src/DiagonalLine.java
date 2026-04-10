import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class DiagonalLine extends Application {

    @Override
    public void start(Stage stage) {
        Pane pane = new Pane();

        Line line = new Line(0, 0, 0, 0);
        line.setStroke(Color.GREEN);
        line.setStrokeWidth(3);

        line.endXProperty().bind(pane.widthProperty());
        line.endYProperty().bind(pane.heightProperty());

        pane.getChildren().add(line);

        Scene scene = new Scene(pane, 400, 300);
        stage.setTitle("Diagonal Line");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
