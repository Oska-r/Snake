package code;

import java.awt.Color;
import java.util.ArrayList;

import code.tools.*;

public class Game {

    private int score;
    private Direction direction;
    private boolean won;
    /** Zeit in Millisekunden pro Tick */
    private int gameSpeed;
    private int[] prevLastPiece;
    private ArrayList<int[]> speedChanges;

    private Food food;
    private GUI gui;
    private World world;
    private Snake snake;

    public void start(){
        setup();

        while (snake.isAlive() && !won) {
            gameloop();
        }
        if(!snake.isAlive()){
        gui.endGame(this);
        start();}
    }

    /**
     * Anfangsbedingungen erstellen.
     * <p>
     * Initialisieren der Notwendigen Atribute und Objekte.
     */
    private void setup() {
        // Basevalues setzen
        direction = Direction.DOWN;
        this.score = 0;
        gameSpeed = 750;
        speedChanges = new ArrayList<>();
        won = false;

        // Initialiesieren der notwendigen Atribute/Objekte
        world = new World(10);
        snake = new Snake();
        prevLastPiece = snake.getParts()[snake.getParts().length - 1];
        gui = new GUI(this);

        // Malen der Snake und des Foods in der GUI
        drawSnake();
        spawnFood();
    }

    /**
     * Malen der Snake oben links im Grid & dem Screen.
     **/
    private void drawSnake() {
        gui.drawBox(prevLastPiece[0], prevLastPiece[1], Color.GREEN);
        gui.drawBox(snake.getParts()[0][0], snake.getParts()[0][1], Color.CYAN);

        for (int i = 1; i < snake.getParts().length; i++) {
            int[] coords = snake.getParts()[i];
            gui.drawBox(coords[0], coords[1], Color.BLUE);
        }
    }

    /**
     * Das Game findet hier jeden Tick statt.
     */
    private void gameloop() {

        // Tick abwarten
        time.wait(gameSpeed);

        for (int i = 0; i < speedChanges.size(); i++) {
            int[] values = speedChanges.get(i);
            values[0]++; // Zahl der Ticks die Speedboost schon besteht erhöhen

            if (values[0] > 8) {
                gameSpeed += values[1]; // Gamespeed updaten
                speedChanges.remove(i); // speedchange entfernen
                i--; // Index eins zurück setzen um selben Index erneut zu überprüfen aufgrund von
                     // Nachrückern
            }
        }

        prevLastPiece = snake.getParts()[snake.getParts().length - 1];
        snake.move(direction);

        if (foodCollidesSnake()) {
            if(snake.getParts().length + 1 >= GUI.WIDTH / 5){
                this.win();
            }
            MusicPlayer.playMusic("Music/eat.wav");

            if (food instanceof SuperFood) {
                SuperFood superFood = (SuperFood) food; // zu SuperFood casten
                int speedIncrease = superFood.getSpeedIncrease();
                int changedSpeed = gameSpeed - speedIncrease;
                setGameSpeed(changedSpeed); // Gemespeed erhöhen
                int[] values = { 0, speedIncrease };
                speedChanges.add(values); // neuen Speedchange zur Liste hinzufügen
            }
            if (food instanceof BigFood) {
                BigFood bigFood = (BigFood) food; // zu SuperFood casten
                
                for(int i = 0; i < bigFood.getSize(); i++){
                    snake.eat();
                }
            }

            score += food.getPoints();
            String titel = "Score: " + score;
            gui.setTitle(titel);
            snake.eat();
            spawnFood();
        }

        int[] snake_head = snake.getParts()[0];

        if (snake_head[0] > world.getLength() - 1 || snake_head[0] < 0 || snake_head[1] > world.getLength() - 1
                || snake_head[1] < 0) {
            snake.die();
        } else {
            drawSnake();
        }
    }

    /**
     * Spawnt neues zufälliges Food an zufälliger Position.
     * <p>
     * Verhindert spawnen innerhalb der Schlange.
     */
    private void spawnFood() {
        // Initialisierung der Variabelen außerhalb der while-Schleife, zum Sparen von
        // Kapazitäten
        int ran_x;
        int ran_y;
        int[] ran_coords = new int[2];
        int ranFoodType;
        while (true) {
            // Generieren der Koordinaten für das Food
            int worldLength = world.getLength();
            ran_x = (int) (Math.random() * worldLength);
            ran_y = (int) (Math.random() * worldLength);
            ran_coords[0] = ran_x;
            ran_coords[1] = ran_y;

            // mit gleicher Warscheinlichkeit erstellt er Food oder SuperFood
            ranFoodType = (int) (Math.random() * 3);

            if (ranFoodType == 0) {
                food = new Fruit(ran_coords, Color.ORANGE);
            }
            if (ranFoodType == 1) {
                int points = (int) (Math.random() * 3) + 1;
                food = new BigFood(ran_coords, Color.MAGENTA, points, points);
            } else if(ranFoodType == 2)
                food = new SuperFood(ran_coords, this);

            if (!foodCollidesSnake()) {
                Color foodColor = food.getColor();
                gui.drawBox(ran_x, ran_y,foodColor);
                break;
            }
        }
    }

    /**
     * Überprüft ob die Schlange das Food berührt.
     * 
     * @return ob die Schlange das Food berührt.
     */
    private boolean foodCollidesSnake() {
        int[][] snakeParts = snake.getParts();

        int[] foodCoords = food.getCoords();
        for (int i = 0; i < snakeParts.length; i++) {
            if (foodCoords[0] == snakeParts[i][0] && foodCoords[1] == snakeParts[i][1]) {
                return true;
            }
        }
        return false;
    }

    private void win(){
        won = true;
        gui.win();
        MusicPlayer.playMusic("Music/win.wav");
        this.start();
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    /**
     * Ändert gesamten Gamespeed.
     * 
     * @param tickTime Zeit in Milliskeunden pro Tick.
     */
    public void setGameSpeed(int tickTime) {
        if (tickTime > 0) {
            gameSpeed = tickTime;
        }
    }

    public int getGameSpeed() {
        return gameSpeed;
    }

}