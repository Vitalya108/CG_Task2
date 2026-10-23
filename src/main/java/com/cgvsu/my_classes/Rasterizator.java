package com.cgvsu.my_classes;

import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public interface Rasterizator<T extends RasterizeObject> {
    void rasterize(PixelWriter pw, T object);
}
