package com.cgvsu.my_classes;

import com.cgvsu.rasterization.Rasterization;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public class SectorRasterizator implements Rasterizator<Sector> {
    @Override
    public void rasterize(PixelWriter pw, Sector s) {
        Rasterization.fillSector(pw, s.getX(), s.getY(), s.getRadius(),
                s.getStartAngle(), s.getSectorAngle(),
                s.getColor1(), s.getColor2());
    }
}
