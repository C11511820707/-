package mis.javafxtemperature;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AppTemperature extends Application {

    @Override
    public void start(Stage stage) {
        Image image = new Image(getClass().getResourceAsStream("/溫度.jpeg"));
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(140);

        Label CelsiusLable = new Label("華氏溫度 (°C)");
        TextField CelsiusField = new TextField();
        CelsiusField.setPromptText("輸入溫度數值");
        CelsiusField.setMaxWidth(200);

        Button calcButton = new Button("計算攝氏溫度");
        Label resultLabel = new Label();

        calcButton.setOnAction(e -> {
            double c = Double.parseDouble(CelsiusField.getText());
            double Fahrenheit = c * 9.0 / 5.0 + 32;

            if (Fahrenheit < 15) {
                resultLabel.setText(String.format("%.1f °F ， 冷", Fahrenheit));
            } else if (15 <= Fahrenheit && Fahrenheit <= 27) {
                resultLabel.setText(String.format("%.1f °F , 舒適", Fahrenheit));
            } else {
                resultLabel.setText(String.format("%.1f °F , 熱", Fahrenheit));
            }
        });

        VBox rightBox = new VBox(10, CelsiusLable, CelsiusField, calcButton, resultLabel);

        imageView.setFitWidth(110);
        imageView.setFitHeight(150);

        HBox root = new HBox(16, imageView, rightBox);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 420, 220);
        stage.setTitle("溫度換算");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
