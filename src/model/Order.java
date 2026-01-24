package model;

public class Order {
    public String username, clothType, color;
    public double chest, waist, length;

    public Order(String u, String c, double ch,
                 double w, double l, String col) {
        username = u;
        clothType = c;
        chest = ch;
        waist = w;
        length = l;
        color = col;
    }
}
