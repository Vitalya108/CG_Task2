package com.cgvsu;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import com.cgvsu.rasterization.Rasterization;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FillSectorTest {

    @Mock
    PixelWriter pw;

    ArgumentCaptor<Integer> xCaptor = ArgumentCaptor.forClass(Integer.class);
    ArgumentCaptor<Integer> yCaptor = ArgumentCaptor.forClass(Integer.class);
    ArgumentCaptor<Color> colorCaptor = ArgumentCaptor.forClass(Color.class);

    @Test
    void testSectorDrawsPoints() {
        Rasterization.fillSector(pw, 100, 100, 50, 0, 90, Color.RED, Color.BLUE);

        verify(pw, atLeastOnce())
                .setColor(xCaptor.capture(), yCaptor.capture(), colorCaptor.capture());

        List<Integer> xValues = xCaptor.getAllValues();
        List<Integer> yValues = yCaptor.getAllValues();

        assertTrue(xValues.size() > 1000,
                "Сектор 90° радиусом 50 должен содержать >1000 пикселей, а содержит: " + xValues.size());
    }

    @Test
    void testSectorDrawsZeroAngle() {
        Rasterization.fillSector(pw, 100, 100, 50, 20, 0, Color.RED, Color.BLUE);

        verify(pw, atLeastOnce())
                .setColor(xCaptor.capture(), yCaptor.capture(), colorCaptor.capture());

        List<Integer> xValues = xCaptor.getAllValues();
        List<Integer> yValues = yCaptor.getAllValues();

        assertTrue(xValues.isEmpty(),
                "Сектор должен быть пустым, а содержит: " + xValues.size());
    }

    @Test
    void testZeroAngleDrawsNothing() {
        // Act
        Rasterization.fillSector(pw, 100, 100, 50, 45, 0, Color.RED, Color.BLUE);

        // Assert: setColor НЕ должен был вызваться ни разу
        verify(pw, never()).setColor(anyInt(), anyInt(), any());
    }


}
