package model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class PolygonTest {

    @Test
    public void testValidPolygon() {
        Polygon polygon = new Polygon(List.of(0, 1, 2), List.of(3, 4, 5), List.of(6, 7, 8));
        Assertions.assertEquals(3, polygon.size());
        Assertions.assertEquals(List.of(3, 4, 5), polygon.getTextureVertexIndices());
    }

    @Test
    public void testPolygonWithoutTexturesAndNormals() {
        Polygon polygon = new Polygon(List.of(0, 1, 2));
        Assertions.assertTrue(polygon.getTextureVertexIndices().isEmpty());
        Assertions.assertTrue(polygon.getNormalIndices().isEmpty());
    }

    @Test
    public void testTwoVerticesThrows() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Polygon(List.of(0, 1)));
    }

    @Test
    public void testEmptyPolygonThrows() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Polygon(List.of()));
    }

    @Test
    public void testTextureCountMismatchThrows() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new Polygon(List.of(0, 1, 2), List.of(0, 1), List.of()));
    }

    @Test
    public void testNormalCountMismatchThrows() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new Polygon(List.of(0, 1, 2), List.of(), List.of(0, 1, 2, 3)));
    }
}
