package com.cgvsu.my_classes;

import javafx.scene.paint.Color;

public abstract class ColoredRasterizeObject extends RasterizeObject {
    private Color color1;
    private Color color2;

    protected ColoredRasterizeObject(int x, int y, Color color1, Color color2) {
        super(x, y);
        this.color1 = color1;
        this.color2 = color2;
    }

    public Color getColor1() {return color1;}

    public Color getColor2() {return color2;}

    public void setColor1(Color c) {this.color1 = c;}

    public void setColor2(Color c) {this.color2 = c;}
}
