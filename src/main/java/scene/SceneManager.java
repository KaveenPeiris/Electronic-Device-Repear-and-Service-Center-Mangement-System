package scene;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class SceneManager {

    private static Stage stage;

    public static void setStage(Stage primaryStage) {
        stage = primaryStage;
    }

    public static void switchPage(String fxmlFile) {
        if (fxmlFile == null || fxmlFile.isBlank() || fxmlFile.endsWith("/")) {
            throw new IllegalArgumentException("Invalid FXML file path: " + fxmlFile);
        }

        String normalizedPath = fxmlFile.startsWith("/") ? fxmlFile : "/View/" + fxmlFile;
        URL resource = SceneManager.class.getResource(normalizedPath);

        if (resource == null) {
            throw new IllegalArgumentException("FXML file not found on classpath: " + normalizedPath);
        }

        try {
            FXMLLoader loader = new FXMLLoader(resource);
            Parent parent = loader.load();

            Scene scene = new Scene(parent);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load FXML: " + normalizedPath, e);
        }
    }
}