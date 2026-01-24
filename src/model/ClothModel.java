package model;

public class ClothModel {
    private String type;
    private double chest;
    private double waist;
    private double length;

    public ClothModel(String type, double chest, double waist, double length) {
        this.type = type;
        this.chest = chest;
        this.waist = waist;
        this.length = length;
    }

    public double getPreviewWidth() {
        return chest * 2; // scaled
    }

    public double getPreviewHeight() {
        return length * 2; // scaled
    }

    public String getType() {
        return type;
    }
}
