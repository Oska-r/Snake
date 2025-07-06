
package code;

import java.awt.*;
import java.util.*;
import javax.swing.JPanel;

class Grid extends JPanel {
    private ArrayList<Square> squares; // Liste aller gemalten Quadrate.

    public Grid() {
        squares = new ArrayList<>();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Hintergrund einstellen
        g.setColor(Color.black);
        g.fillRect(0, 0, GUI.WIDTH, GUI.WIDTH);

        // Farbe des Grids
        g.setColor(Color.GREEN);

        // das Grid malen (10x10 grid mit 50x50 Quadraten)
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                g.fillRect((i * 50)+1, (j * 50)+1, 48, 48);
            }
        }

        // Quadrate an ihrer Position mit ihrer Farbe malen
        for (Square s : squares) {
            g.setColor(s.getColor());
            g.fillRect((s.getPosition().x * 50)+1, (s.getPosition().y * 50)+1, 48,48);
        }
    }

    // Methode um Quadrate an Position mit Farbe hinzufügen
    public void addSquare(int x, int y, Color color) {
        squares.add(new Square(new Point(x, y), color));
    }
}