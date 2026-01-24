package model;

import db.DBConnection;

import java.sql.*;

public class AppointmentService {

    public static boolean canBook(Date date, Time time) {

        try (Connection c = DBConnection.getConnection()) {

            PreparedStatement ps =
                c.prepareStatement(
                    "SELECT COUNT(*) FROM appointments WHERE appointment_date=? AND appointment_time=?"
                );

            ps.setDate(1, date);
            ps.setTime(2, time);

            ResultSet rs = ps.executeQuery();
            rs.next();

            return rs.getInt(1) < ShopConfig.EMPLOYEES;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
