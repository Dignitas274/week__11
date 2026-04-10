import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TrafficLight extends Application {

    @Override
    public void start(Stage stage) {
        Circle red = new Circle(30);
        Circle yellow = new Circle(30);
        Circle green = new Circle(30);

        red.setFill(Color.RED);
        yellow.setFill(Color.YELLOW);
        green.setFill(Color.GREEN);

        red.setStroke(Color.DARKGRAY);
        yellow.setStroke(Color.DARKGRAY);
        green.setStroke(Color.DARKGRAY);

        red.setStrokeWidth(2);
        yellow.setStrokeWidth(2);
        green.setStrokeWidth(2);

        red.setOpacity(1.0);
        yellow.setOpacity(0.3);
        green.setOpacity(0.3);

        Text label = new Text("Stop");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        label.setFill(Color.WHITE);

        VBox box = new VBox(5, red, yellow, green, label);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(20));

        Scene scene = new Scene(box, 120, 280);
        scene.setFill(Color.DARKGRAY);

        stage.setTitle("Traffic Light");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
