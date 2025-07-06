package code;
import java.awt.Point;
import java.awt.Color;
/**
 * Einzelnes Quadrat was gemalt werden soll.
 */
class Square {
    private Point position;
    private Color color;

    public Square(Point position, Color color) {
        this.position = position;
        this.color = color;
    }
    public Point getPosition(){
        return position;
    }

    public Color getColor(){
        return color;
    }
}