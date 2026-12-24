package model;

import java.util.List;

public class TriangulatedModel extends Model {

    public TriangulatedModel(Model source, List<Polygon> triangles) {
        super(source.getVertices(), source.getTextureVertices(), source.getNormals(), triangles);
        for (Polygon polygon : triangles) {
            if (polygon.size() != 3) {
                throw new IllegalArgumentException("в модели все полигоны должны быть треугольниками");
            }
        }
    }
}
