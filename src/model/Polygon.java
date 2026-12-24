package model;

import java.util.List;

public class Polygon {
    private final List<Integer> vertexIndices;
    private final List<Integer> textureVertexIndices;
    private final List<Integer> normalIndices;

    public Polygon(List<Integer> vertexIndices,
                   List<Integer> textureVertexIndices,
                   List<Integer> normalIndices) {
        if (vertexIndices.size() < 3) {
            throw new IllegalArgumentException("у полигона должно быть не меньше трёх вершин");
        }
        checkSize(textureVertexIndices, vertexIndices.size(), "текстурных вершин");
        checkSize(normalIndices, vertexIndices.size(), "нормалей");

        this.vertexIndices = List.copyOf(vertexIndices);
        this.textureVertexIndices = List.copyOf(textureVertexIndices);
        this.normalIndices = List.copyOf(normalIndices);
    }

    public Polygon(List<Integer> vertexIndices) {
        this(vertexIndices, List.of(), List.of());
    }

    public List<Integer> getVertexIndices() {
        return vertexIndices;
    }

    public List<Integer> getTextureVertexIndices() {
        return textureVertexIndices;
    }

    public List<Integer> getNormalIndices() {
        return normalIndices;
    }

    public int size() {
        return vertexIndices.size();
    }

    private static void checkSize(List<Integer> indices, int expected, String name) {
        if (!indices.isEmpty() && indices.size() != expected) {
            throw new IllegalArgumentException("Количество " + name + " должно совпадать с количеством вершин");
        }
    }
}
