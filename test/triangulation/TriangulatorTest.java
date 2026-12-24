package triangulation;

import model.Model;
import model.Polygon;
import model.TriangulatedModel;
import model.Vector2f;
import model.Vector3f;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TriangulatorTest {

    private static List<Integer> vertexIndicesOf(Polygon polygon) {
        return polygon.getVertexIndices();
    }

    @Test
    public void testTriangleStaysTheSame() {
        List<Polygon> result = Triangulator.triangulate(new Polygon(List.of(5, 6, 7)));
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(List.of(5, 6, 7), vertexIndicesOf(result.get(0)));
    }

    @Test
    public void testQuadGivesTwoTriangles() {
        List<Polygon> result = Triangulator.triangulate(new Polygon(List.of(0, 1, 2, 3)));
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals(List.of(0, 1, 2), vertexIndicesOf(result.get(0)));
        Assertions.assertEquals(List.of(0, 2, 3), vertexIndicesOf(result.get(1)));
    }

    @Test
    public void testPentagonGivesThreeTriangles() {
        List<Polygon> result = Triangulator.triangulate(new Polygon(List.of(10, 11, 12, 13, 14)));
        Assertions.assertEquals(3, result.size());
        Assertions.assertEquals(List.of(10, 11, 12), vertexIndicesOf(result.get(0)));
        Assertions.assertEquals(List.of(10, 12, 13), vertexIndicesOf(result.get(1)));
        Assertions.assertEquals(List.of(10, 13, 14), vertexIndicesOf(result.get(2)));
    }

    @Test
    public void testPolygonWithManyVertices() {
        int n = 100;
        List<Integer> indices = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) {
            indices.add(i);
        }
        Assertions.assertEquals(n - 2, Triangulator.triangulate(new Polygon(indices)).size());
    }

    @Test
    public void testAllResultPolygonsAreTriangles() {
        for (Polygon triangle : Triangulator.triangulate(new Polygon(List.of(0, 1, 2, 3, 4, 5)))) {
            Assertions.assertEquals(3, triangle.size());
        }
    }

    @Test
    public void testTextureIndicesFollowVertices() {
        Polygon quad = new Polygon(List.of(0, 1, 2, 3), List.of(10, 11, 12, 13), List.of());
        List<Polygon> result = Triangulator.triangulate(quad);
        Assertions.assertEquals(List.of(10, 11, 12), result.get(0).getTextureVertexIndices());
        Assertions.assertEquals(List.of(10, 12, 13), result.get(1).getTextureVertexIndices());
        Assertions.assertTrue(result.get(0).getNormalIndices().isEmpty());
    }

    @Test
    public void testNormalIndicesFollowVertices() {
        Polygon quad = new Polygon(List.of(0, 1, 2, 3), List.of(), List.of(20, 21, 22, 23));
        List<Polygon> result = Triangulator.triangulate(quad);
        Assertions.assertEquals(List.of(20, 21, 22), result.get(0).getNormalIndices());
        Assertions.assertEquals(List.of(20, 22, 23), result.get(1).getNormalIndices());
        Assertions.assertTrue(result.get(0).getTextureVertexIndices().isEmpty());
    }

    private static Model sampleModel() {
        List<Vector3f> vertices = List.of(
                new Vector3f(0, 0, 0), new Vector3f(1, 0, 0), new Vector3f(1, 1, 0), new Vector3f(0, 1, 0),
                new Vector3f(2, 2, 2));
        List<Vector2f> textures = List.of(new Vector2f(0, 0), new Vector2f(1, 1));
        List<Vector3f> normals = List.of(new Vector3f(0, 0, 1));
        List<Polygon> polygons = List.of(
                new Polygon(List.of(0, 1, 2, 3)),      // четырёхугольник
                new Polygon(List.of(1, 2, 4)));         // треугольник
        return new Model(vertices, textures, normals, polygons);
    }

    @Test
    public void testModelPolygonCount() {
        TriangulatedModel result = Triangulator.triangulate(sampleModel());
        Assertions.assertEquals(3, result.getPolygons().size());
    }

    @Test
    public void testModelDataIsNotChanged() {
        Model source = sampleModel();
        TriangulatedModel result = Triangulator.triangulate(source);
        Assertions.assertEquals(source.getVertices(), result.getVertices());
        Assertions.assertEquals(source.getTextureVertices(), result.getTextureVertices());
        Assertions.assertEquals(source.getNormals(), result.getNormals());
    }

    @Test
    public void testSourceModelIsNotModified() {
        Model source = sampleModel();
        Triangulator.triangulate(source);
        Assertions.assertEquals(2, source.getPolygons().size());
        Assertions.assertEquals(4, source.getPolygons().get(0).size());
    }

    @Test
    public void testResultIsModel() {
        Model result = Triangulator.triangulate(sampleModel());
        Assertions.assertTrue(result instanceof TriangulatedModel);
    }

    @Test
    public void testModelWithoutPolygons() {
        Model empty = new Model(List.of(), List.of(), List.of(), List.of());
        Assertions.assertTrue(Triangulator.triangulate(empty).getPolygons().isEmpty());
    }

    @Test
    public void testNullModelThrows() {
        Assertions.assertThrows(NullPointerException.class, () -> Triangulator.triangulate((Model) null));
    }

    @Test
    public void testTriangulatedModelRejectsNonTriangles() {
        Model source = sampleModel();
        List<Polygon> quad = List.of(new Polygon(List.of(0, 1, 2, 3)));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new TriangulatedModel(source, quad));
    }

    @Test
    public void testPickTakesFirstAndTwoNeighbours() {
        List<Integer> indices = List.of(10, 11, 12, 13, 14);
        Assertions.assertEquals(List.of(10, 11, 12), Triangulator.pick(indices, 1));
        Assertions.assertEquals(List.of(10, 12, 13), Triangulator.pick(indices, 2));
        Assertions.assertEquals(List.of(10, 13, 14), Triangulator.pick(indices, 3));
    }

    @Test
    public void testPickOfEmptyListIsEmpty() {
        Assertions.assertTrue(Triangulator.pick(List.of(), 1).isEmpty());
    }
}
