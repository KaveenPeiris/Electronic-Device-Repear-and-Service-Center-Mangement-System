import javafx.application.Application;
import javafx.stage.Stage;
import scene.SceneManager;

public class Stater extends Application {

    public static void main(String[] args){
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        SceneManager.setStage(stage);

        SceneManager.switchPage("/View/loginpage.fxml");
    }
}
