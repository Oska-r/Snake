package code;

import java.awt.Color;

/**
 * Klasse zum Essen was dich um mehrere Punkte wachsen lässt.
 */
public class BigFood extends Food {
    private int size;

    public BigFood(int[] coords, Color color, int points, int size){
        super(coords, color, points);
        this.size = size;
    }
    public int getSize(){
        return size;
    }
}
