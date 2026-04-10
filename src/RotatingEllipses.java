import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.stage.Stage;

class EllipsePane extends Pane {

    @Override
    public void setWidth(double w) {
        super.setWidth(w);
        paintEllipses();
    }

    @Override
    public void setHeight(double h) {
        super.setHeight(h);
        paintEllipses();
    }

    private void paintEllipses() {
        getChildren().clear();
        double cx = getWidth() / 2;
        double cy = getHeight() / 2;
        double rx = getWidth() / 2 - 50;
        double ry = getHeight() / 2 - 50;

        for (int i = 0; i < 16; i++) {
            Ellipse e = new Ellipse(cx, cy, rx, ry);
            e.setFill(Color.WHITE);
            e.setStroke(Color.color(Math.random(), Math.random(), Math.random()));
            e.setRotate(i * 180.0 / 16);
            getChildren().add(e);
        }
    }
}

public class RotatingEllipses extends Application {

    @Override
    public void start(Stage stage) {
        EllipsePane pane = new EllipsePane();

        Scene scene = new Scene(pane, 500, 500);
        stage.setTitle("Rotating Ellipses");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
