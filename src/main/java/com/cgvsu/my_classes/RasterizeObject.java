package com.cgvsu.my_classes;

import javafx.scene.image.PixelWriter;

public abstract class RasterizeObject {
    private int x;
    private int y;

    public RasterizeObject(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public abstract void rasterize(PixelWriter pw);
}