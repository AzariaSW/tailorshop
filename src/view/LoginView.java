package view;

import db.DBConnection;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.*;

public class LoginView {

    public static void show(Stage stage) {

        TextField user = new TextField();
        PasswordField pass = new PasswordField();
        Button login = new Button("Login");
        Button signup = new Button("Sign Up");

        VBox box = new VBox(10,
                new Label("Username"), user,
                new Label("Password"), pass,
                login, signup);

        login.setOnAction(e -> {
            try (Connection c = DBConnection.getConnection()) {
                PreparedStatement ps =
                        c.prepareStatement(
                                "SELECT * FROM users WHERE username=? AND password=?");
                ps.setString(1, user.getText());
                ps.setString(2, pass.getText());

                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    if (rs.getString("role").equals("OWNER"))
                        OwnerDashboard.show(stage);
                    else
                        CustomerDashboard.show(stage, user.getText());
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        signup.setOnAction(e -> SignUpView.show(stage));

        stage.setScene(new Scene(box, 300, 250));
        stage.setTitle("Tailor Shop Login");
        stage.show();
    }
}
