package ui;

import model.Model;
import model.Polygon;
import model.TriangulatedModel;

import javax.swing.*;
import java.awt.*;
public class TriangulationWindow extends JFrame {

    public TriangulationWindow(Model original, TriangulatedModel result) {
        super("Триангуляция куба");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        ModelPanel modelPanel = new ModelPanel(original, result);

        JTextArea textArea = new JTextArea(describe(original, result));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(200, 450));

        JLabel legend = new JLabel(
                "синие линии - рёбра граней самого куба, красные линии- диагонали,добавленные триангуляцией");

        add(modelPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.EAST);
        add(legend, BorderLayout.SOUTH);

        setResizable(false);
        pack();
        setLocationRelativeTo(null);
    }
    private static String describe(Model original, TriangulatedModel result) {
        StringBuilder sb = new StringBuilder();
        sb.append("Полигонов было: ").append(original.getPolygons().size()).append("\n");
        sb.append("Треугольников стало: ").append(result.getPolygons().size()).append("\n\n");
        for (Polygon triangle : result.getPolygons()) {
            sb.append("f");
            for (int index : triangle.getVertexIndices()) {
                sb.append(" ").append(index + 1);
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
