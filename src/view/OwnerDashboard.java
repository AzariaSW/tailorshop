package view;

import db.DBConnection;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class OwnerDashboard {

    public static void show(Stage stage) {

        ListView<String> list = new ListView<>();

        Button backbtn = new Button("Back to Login");
        backbtn.setOnAction(e -> LoginView.show(stage));
        list.getItems().add("=== Orders and Appointments ===");
        String sql =
            "SELECT u.username, " +
            "       o.cloth_type, o.color, o.chest, o.waist, o.length, " +
            "       a.appointment_date, a.appointment_time " +
            "FROM orders o " +
            "JOIN users u ON o.user_id = u.id " +
            "LEFT JOIN appointments a ON a.username = u.username";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                String item =
                        "User: " + rs.getString("username") +
                        " | Cloth: " + rs.getString("cloth_type") +
                        " | Color: " + rs.getString("color") +
                        " | Chest: " + rs.getDouble("chest") + "cm" +
                        " | Waist: " + rs.getDouble("waist") + "cm" +
                        " | Length: " + rs.getDouble("length") + "cm" +
                        " | Appointment: " +
                        (rs.getDate("appointment_date") != null
                            ? rs.getDate("appointment_date") + " " + rs.getTime("appointment_time")
                            : "Not scheduled");

                list.getItems().add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        HBox container = new HBox(10, list, backbtn);
        stage.setScene(new Scene(container, 700, 450));
        stage.setTitle("Owner Dashboard");
        stage.show();
    }
}
