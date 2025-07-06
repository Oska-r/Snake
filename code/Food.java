package code;
import java.awt.Color;
/**
 * Abstrakte Klasse des Essens, mit Koordinaten, Farbe & Punkte.
 */
public abstract class Food {
    private int[] coords = new int[2];
    private Color color;
    private int points;
    
    public Food(int[] coords, Color color, int points) {
        this.coords = coords;
        this.color = color;
        this.points = points;
    }

    // getter und setter
    public int[] getCoords() {
        return coords;
    }

    public Color getColor() {
        return color;
    }

    public int getPoints() {
        return points;
    }
}