import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import controller.LoginController;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        TextField username = new TextField();
        username.setPromptText("Username");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Button loginBtn = new Button("Login");

        loginBtn.setOnAction(e -> {
            LoginController controller = new LoginController();
            boolean success = controller.login(username.getText(), password.getText());

            Alert alert = new Alert(success ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR);
            alert.setContentText(success ? "Login Success" : "Login Failed");
            alert.show();
        });

        VBox root = new VBox(10, username, password, loginBtn);
        Scene scene = new Scene(root, 300, 200);

        stage.setScene(scene);
        stage.setTitle("DMS Login");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}