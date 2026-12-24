package ui;

import model.Model;
import model.Polygon;
import model.TriangulatedModel;
import model.Vector3f;

import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ModelPanel extends JPanel {
    private static final int SCALE = 250;
    private static final int LEFT = 60;
    private static final int BOTTOM = 400;

    private final Model original;
    private final TriangulatedModel result;

    public ModelPanel(Model original, TriangulatedModel result) {
        this.original = original;
        this.result = result;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(500, 450));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        List<Vector3f> vertices = result.getVertices();
        int[] sx = new int[vertices.size()];
        int[] sy = new int[vertices.size()];
        for (int i = 0; i < vertices.size(); i++) {
            Vector3f v = vertices.get(i);
            sx[i] = (int) (LEFT + (v.x() + 0.5 * v.z()) * SCALE);
            sy[i] = (int) (BOTTOM - (v.y() + 0.35 * v.z()) * SCALE);
        }

        Set<String> originalEdges = new HashSet<>();
        for (Polygon polygon : original.getPolygons()) {
            List<Integer> idx = polygon.getVertexIndices();
            for (int i = 0; i < idx.size(); i++) {
                originalEdges.add(edgeKey(idx.get(i), idx.get((i + 1) % idx.size())));
            }
        }
        g2.setStroke(new BasicStroke(2f));
        for (Polygon triangle : result.getPolygons()) {
            List<Integer> idx = triangle.getVertexIndices();
            for (int i = 0; i < 3; i++) {
                int a = idx.get(i);
                int b = idx.get((i + 1) % 3);
                if (originalEdges.contains(edgeKey(a, b))) {
                    g2.setColor(Color.BLUE);
                } else {
                    g2.setColor(Color.RED);
                }
                g2.drawLine(sx[a], sy[a], sx[b], sy[b]);
            }
        }
        g2.setColor(Color.BLACK);
        for (int i = 0; i < sx.length; i++) {
            g2.fillOval(sx[i] - 3, sy[i] - 3, 6, 6);
            g2.drawString(String.valueOf(i + 1), sx[i] + 6, sy[i] - 6);
        }
    }
    private static String edgeKey(int a, int b) {
        return Math.min(a, b) + "-" + Math.max(a, b);
    }
}
