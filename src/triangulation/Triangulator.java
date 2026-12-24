package triangulation;

import model.Model;
import model.Polygon;
import model.TriangulatedModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
public final class Triangulator {

    private Triangulator() {
    }

    public static TriangulatedModel triangulate(Model model) {
        Objects.requireNonNull(model, "модель не должна быть null");

        List<Polygon> triangles = new ArrayList<>();
        for (Polygon polygon : model.getPolygons()) {
            triangles.addAll(triangulate(polygon));
        }
        return new TriangulatedModel(model, triangles);
    }

    public static List<Polygon> triangulate(Polygon polygon) {
        List<Polygon> triangles = new ArrayList<>();
        for (int i = 1; i < polygon.size() - 1; i++) {
            triangles.add(new Polygon(
                    pick(polygon.getVertexIndices(), i),
                    pick(polygon.getTextureVertexIndices(), i),
                    pick(polygon.getNormalIndices(), i)));
        }
        return triangles;
    }
    static List<Integer> pick(List<Integer> indices, int i) {
        if (indices.isEmpty()) {
            return List.of();
        }
        return List.of(indices.get(0), indices.get(i), indices.get(i + 1));
    }
}
