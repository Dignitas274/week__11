import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ProfileCard extends Application {

    @Override
    public void start(Stage stage) {
        Label name = new Label("John Smith");
        name.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        name.setTextFill(Color.WHITE);

        HBox top = new HBox(name);
        top.setPadding(new Insets(12));
        top.setStyle("-fx-background-color: #2C3E50;");

        Label deptKey = new Label("Department:");
        Label deptVal = new Label("Computer Science");
        Label yearKey = new Label("Year:");
        Label yearVal = new Label("2");
        Label gpaKey = new Label("GPA:");
        Label gpaVal = new Label("3.75");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.add(deptKey, 0, 0);
        grid.add(deptVal, 1, 0);
        grid.add(yearKey, 0, 1);
        grid.add(yearVal, 1, 1);
        grid.add(gpaKey, 0, 2);
        grid.add(gpaVal, 1, 2);

        Label footer = new Label("New Uzbekistan University");
        footer.setMaxWidth(Double.MAX_VALUE);
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");
        footer.setPadding(new Insets(8));

        BorderPane root = new BorderPane();
        root.setTop(top);
        root.setCenter(grid);
        root.setBottom(footer);

        Scene scene = new Scene(root, 400, 250);
        stage.setTitle("Profile Card");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
