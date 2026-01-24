package view;

import db.DBConnection;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;

public class SignUpView {

    public static void show(Stage stage) {

        TextField user = new TextField();
        PasswordField pass = new PasswordField();
        ComboBox<String> role = new ComboBox<>();
        role.getItems().addAll("CUSTOMER", "OWNER");

        Button create = new Button("Create Account");

        VBox box = new VBox(10,
                new Label("Username"), user,
                new Label("Password"), pass,
                new Label("Role"), role,
                create);

        create.setOnAction(e -> {
            try (Connection c = DBConnection.getConnection()) {
                c.createStatement().executeUpdate(
                        "INSERT INTO users VALUES(NULL,'"
                                + user.getText() + "','"
                                + pass.getText() + "','"
                                + role.getValue() + "')");
                LoginView.show(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        stage.setScene(new Scene(box, 300, 300));
    }
}
