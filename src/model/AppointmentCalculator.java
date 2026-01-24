package model;

public class AppointmentCalculator {

    public static int calculateDuration(String cloth, double length) {

        int base;

        switch (cloth) {
            case "Shirt": base = 30; break;
            case "Pants": base = 45; break;
            case "Dress": base = 60; break;
            default: base = 30;
        }

        if (length > 120)
            base += 15;

        return base;
    }
}
