package code;
import java.awt.Color;

/**
 * Klasse für Essen mit SpeedIncrease.
 */
public class SuperFood extends Food {
    private int speedIncrease;

    public SuperFood(int[] coords, Game game){
        super(coords, Color.RED, 4);
        // Schlange wird 40% schneller
        this.speedIncrease = (int) (game.getGameSpeed() * 0.4);
    }

    public int getSpeedIncrease() {
        return speedIncrease;
    }

    
}