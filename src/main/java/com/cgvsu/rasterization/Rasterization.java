package com.cgvsu.rasterization;

import com.cgvsu.my_classes.MyUtils;
import com.cgvsu.my_classes.Vector3D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public class Rasterization {

    public static void drawRectangle(
            final GraphicsContext graphicsContext,
            final int x, final int y,
            final int width, final int height,
            final Color color)
    {
        final PixelWriter pixelWriter = graphicsContext.getPixelWriter();

        for (int row = y; row < y + height; ++row)
            for (int col = x; col < x + width; ++col)
                pixelWriter.setColor(col, row, color);
    }

    public static void fillSector(
            PixelWriter pixelWriter,
            final int x, final int y,
            final int radius,
            int startAngle, int sectorAngle,
            Color color1, Color color2
    )
    {
//        final PixelWriter pixelWriter = graphicsContext.getPixelWriter();

        if (sectorAngle == 0) {
            return;
        }
        startAngle = ((startAngle % 360) + 360) % 360;
        sectorAngle = sectorAngle > 0 ? Math.min(sectorAngle, 360) : Math.max(sectorAngle, -360);
        int endAngle = startAngle + sectorAngle;

        if (Math.abs(sectorAngle) > 180) {
            int d = 1;
            if (sectorAngle < 0) {
                d = -1;
            }
            fillSector(pixelWriter, x, y, radius, startAngle, d * 180, color1, color2);
            fillSector(pixelWriter, x, y, radius, startAngle + d * 180, endAngle - d * 180, color1, color2);
            return;
        }

        int xc = x + radius;
        int yc = y + radius;

        Vector3D v1 = new Vector3D(
                MyUtils.getXProjection(startAngle,radius),
                -MyUtils.getYProjection(startAngle,radius),
                        0
        );

        Vector3D v2 = new Vector3D(
                MyUtils.getXProjection(endAngle,radius),
                -MyUtils.getYProjection(endAngle,radius),
                        0
        );

        for (int iy = y; iy <= y + radius * 2; iy++) {
            int xLeft = xc - (int)Math.sqrt(radius * radius - (iy - yc) * (iy - yc));
            int xRight = xc + (int)Math.sqrt(radius * radius - (iy - yc) * (iy - yc));

            for (int ix = xLeft; ix <= xRight; ix++) {
                double div = (Math.sqrt((ix - xc) * (ix - xc) + (iy - yc) * (iy - yc))) / radius;

                int red = (int)(255 * (color1.getRed() + div * (color2.getRed() - color1.getRed())));
                int green = (int)(255 * (color1.getGreen() + div * (color2.getGreen() - color1.getGreen())));
                int blue = (int)(255 * (color1.getBlue() + div * (color2.getBlue() - color1.getBlue())));

                Color c = Color.rgb(red, green, blue);

                Vector3D v3 = new Vector3D(ix - xc, iy - yc, 0);

                if (MyUtils.sameZnak(Vector3D.crossProduct(v1, v3).getZ(),
                        Vector3D.crossProduct(v3, v2).getZ(), sectorAngle)) {
                    pixelWriter.setColor(ix, iy, c);
                }
            }
        }
    }
}
