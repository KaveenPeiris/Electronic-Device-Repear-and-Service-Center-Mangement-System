package Conroller.Login;

import Service.LoginService;
import Service.impl.LoginServiceImpl;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import scene.SceneManager;

public class LoginPageController {
LoginService service = new LoginServiceImpl();
    @FXML
    private Label errorLabel;

    @FXML
    private Hyperlink forgotPasswordLink;

    @FXML
    private Button loginButton;

    @FXML
    private PasswordField passwordField;

    @FXML
    private CheckBox rememberCheckBox;

    @FXML
    private Button resetButton;

    @FXML
    private TextField usernameField;

    @FXML
    void LinkForgotPasswordOnAction(ActionEvent event) {

    }

    @FXML
    void btnLoginOnAction(ActionEvent event) {
        if (service.checkLoginDetails(usernameField.getText(),passwordField.getText())){
            SceneManager.switchPage("/View/maindashbord.fxml");

        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) {

    }

}
