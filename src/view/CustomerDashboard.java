package view;

import db.DBConnection;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import model.AppointmentCalculator;
import model.AppointmentService;

import java.sql.Connection;
import java.sql.Time;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerDashboard {

    public static void show(Stage stage, String username) {

        ToggleGroup clothes = new ToggleGroup();
        RadioButton shirt = new RadioButton("Shirt");
        RadioButton pants = new RadioButton("Pants");
        RadioButton dress = new RadioButton("Dress");

        shirt.setToggleGroup(clothes);
        pants.setToggleGroup(clothes);
        dress.setToggleGroup(clothes);

        DatePicker datePicker = new DatePicker();
        ComboBox<String> timeBox = new ComboBox<>();
        timeBox.getItems().addAll(
                "09:00", "09:30", "10:00", "10:30",
                "11:00", "11:30", "13:00", "13:30"
        );

        ColorPicker colorPicker = new ColorPicker();

        TextField chest = new TextField();
        TextField waist = new TextField();
        TextField length = new TextField();

        Button order = new Button("Place Order");

        

        

        
        order.setOnAction(e -> {

    String cloth = ((RadioButton) clothes.getSelectedToggle()).getText();

    try (Connection c = DBConnection.getConnection()) {

        // 1️⃣ Get user_id from username
        PreparedStatement psUser =
                c.prepareStatement("SELECT id FROM users WHERE username=?");
        psUser.setString(1, username);

        ResultSet rs = psUser.executeQuery();
        if (!rs.next()) {
            System.out.println("User not found");
            return;
        }

        int userId = rs.getInt("id");

        // 2️⃣ Insert into orders (MATCHES YOUR TABLE)
        PreparedStatement psOrder =
                c.prepareStatement(
                        "INSERT INTO orders " +
                        "(user_id, cloth_type, color, chest, waist, length) " +
                        "VALUES (?, ?, ?, ?, ?, ?)");

        psOrder.setInt(1, userId);
        psOrder.setString(2, cloth);
        psOrder.setString(3, colorPicker.getValue().toString());
        psOrder.setDouble(4, Double.parseDouble(chest.getText()));
        psOrder.setDouble(5, Double.parseDouble(waist.getText()));
        psOrder.setDouble(6, Double.parseDouble(length.getText()));

        psOrder.executeUpdate();

        // 3️⃣ Appointment logic (UNCHANGED FUNCTIONALITY)
        int duration = AppointmentCalculator.calculateDuration(
                cloth, Double.parseDouble(length.getText()));

        Date date = Date.valueOf(datePicker.getValue());
        Time time = Time.valueOf(timeBox.getValue() + ":00");

        if (AppointmentService.canBook(date, time)) {

            PreparedStatement psApp =
                    c.prepareStatement(
                            "INSERT INTO appointments " +
                            "(username, cloth_type, appointment_date, appointment_time, duration) " +
                            "VALUES (?, ?, ?, ?, ?)");

            psApp.setString(1, username);
            psApp.setString(2, cloth);
            psApp.setDate(3, date);
            psApp.setTime(4, time);
            psApp.setInt(5, duration);

            psApp.executeUpdate();

        } else {
            System.out.println("Slot full");
        }

    } catch (Exception ex) {
        ex.printStackTrace();
    }
});
        Button Backbtn = new Button("Back to Login");
        Backbtn.setOnAction(e -> LoginView.show(stage));    
        


        VBox container = new VBox(10,
                shirt, pants, dress,
                new Label("Color"), colorPicker,
                new Label("Chest (cm)"), chest,
                new Label("Waist (cm)"), waist,
                new Label("Length (cm)"), length,
                new Label("Appointment Date"), datePicker,
                new Label("Appointment Time"), timeBox,
                order,
                Backbtn
                );

        

        stage.setScene(new Scene(container, 600, 400));
        stage.setTitle("Customer Dashboard");
    }
}
