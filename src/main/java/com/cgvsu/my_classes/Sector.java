package com.cgvsu.my_classes;

import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public class Sector extends ColoredRasterizeObject {
    private int radius;
    private int startAngle;
    private int sectorAngle;
    private Rasterizator<Sector> rasterizator;

    public Sector(int x, int y, int radius, int startAngle, int sectorAngle,
                  Color c1, Color c2, Rasterizator<Sector> rasterizator) {
        super(x, y, c1, c2);
        this.radius = radius;
        this.startAngle = startAngle;
        this.sectorAngle = sectorAngle;
        this.rasterizator = rasterizator;
    }

    public int getRadius() {
        return radius;
    }

    public int getStartAngle() {
        return startAngle;
    }

    public int getSectorAngle() {
        return sectorAngle;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public void setStartAngle(int startAngle) {
        this.startAngle = startAngle;
    }

    public void setSectorAngle(int sectorAngle) {
        this.sectorAngle = sectorAngle;
    }

    public void setRasterizator(Rasterizator<Sector> r) {
        this.rasterizator = r;
    }

    @Override
    public void rasterize(PixelWriter pw) {
        this.rasterizator.rasterize(pw, this);
    }
}
