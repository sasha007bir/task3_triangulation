import model.Model;
import model.Polygon;
import model.TriangulatedModel;
import model.Vector3f;
import triangulation.Triangulator;
import ui.TriangulationWindow;

import javax.swing.*;
import java.util.List;
//Я СДАЮ ВАМ ТАСК ВТОРОЙ РАЗ. ИЗНАЧАЛЬНО ВЫ МНЕ СКАЗАЛИ ЧТО ВСЕ ОК, НО ЧТО НАДО БЫЛО
//СДЕЛАТЬ ВСЕ В ОТДЕЛЬНОМ ИНТЕРФЕЙСЕ, я это реализовал и допилить в тестах Pick, я вот доделал всё.
public class Main {
    public static void main(String[] args) {
        List<Vector3f> vertices = List.of(
                new Vector3f(0, 0, 0), new Vector3f(1, 0, 0), new Vector3f(1, 1, 0), new Vector3f(0, 1, 0),
                new Vector3f(0, 0, 1), new Vector3f(1, 0, 1), new Vector3f(1, 1, 1), new Vector3f(0, 1, 1));
        List<Polygon> faces = List.of(
                face(0, 3, 2, 1), face(4, 5, 6, 7), face(0, 1, 5, 4),
                face(1, 2, 6, 5), face(2, 3, 7, 6), face(3, 0, 4, 7));
        Model cube = new Model(vertices, List.of(), List.of(), faces);

        TriangulatedModel result = Triangulator.triangulate(cube);
        SwingUtilities.invokeLater(() -> new TriangulationWindow(cube, result).setVisible(true));
    }

    private static Polygon face(int... indices) {
        return new Polygon(java.util.Arrays.stream(indices).boxed().toList());
    }
}
