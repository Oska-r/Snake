package code;
import java.util.ArrayList;
import java.util.Arrays;

public class Snake{
    private ArrayList<int[]> parts;    // Koordinaten aller Snaketeile, Kopf ist erstes Element
    private boolean alive;
    private int amountJustEaten;

    public Snake(){
        parts = new ArrayList<int[]>();
        alive = true;
        parts = new ArrayList<int[]>();

        // Snake wird oben links mit einer Länge von 4 intialisierst
        for(int i = 3; i >= 0; i--){
            int[] coords = {0, i};
            parts.add(coords);
        }
    }

    /**
     * Bewegt die Koordinaten der Schlange in gegebene Richtung.
     * Der Kopf bekommt neue Koordinaten, der Rest wird eins nach vorne gesetzt.
     * @param direction Richtung in die die Schlange sich bewegen soll.
     */
    
    public void move(Direction direction) {
        int coords[] = new int[2];

        if(amountJustEaten > 0){
            amountJustEaten--;

            // bisheriger Teil bleibt "stehen", Arrayliste wird um eins größer, Index 0 & 1 sind am Ende gleich
            parts.add(0, parts.get(0)); // bisheriger erster Teil, wird kopiert und an Index 0 gesetzt, der Rest wird um ein Index nach "rechts" verschoben
        } else{
            // Beginnt am Ende der Snake und setzt letztes Teil dem davorigen gleich, Index 0 & 1 sind am Ende gleich
            for (int i = parts.size() - 1; i >= 1; i--) {
                parts.set(i, parts.get(i - 1)); 
            }
        }

        // Koordinaten des Kopfes, Arrayliste macht sonst scheiße
        coords = Arrays.copyOf(parts.get(0), parts.get(0).length);

        // Nach Richtung werden Koordinaten inkrementiert
        switch (direction) {
            case UP:
                coords[1] -= 1;
                break;
            case DOWN:
                coords[1] += 1;
                break;
            case LEFT:
                coords[0] -= 1;
                break;
            case RIGHT:
                coords[0] += 1;
                break;
            default:
                break;
        }

    
        // Falls neue Koordinaten nicht gleich dem Teil vor dem Kopf sind (hier Index 2, da 0 & 1 noch gleich sind), werden neue Kopfkoordinaten gesetzt
        if (coords[0] != parts.get(2)[0] | coords[1] != parts.get(2)[1]) {
            parts.set(0, coords);
            
        }   else{
                int[] offset = {parts.get(1)[0] - parts.get(2)[0], parts.get(1)[1] - parts.get(2)[1]};

                int[] new_head = {parts.get(0)[0] + offset[0], parts.get(0)[1] + offset[1]};

                parts.set(0, new_head);
        }

        for (int i = parts.size() - 1; i >= 1; i--) {
            // überprüft ob Kopfposition irgendwo anders schon im Array ist, falls ja stirbt die Schlange
            if(parts.get(i)[0] == parts.get(0)[0] && parts.get(i)[1] == parts.get(0)[1]){
                this.die();
            }
        }
    }

    public void die(){
        this.alive = false;
    }

    public void eat(){
        amountJustEaten++;
    }

    // Geter und Setter
    public boolean isAlive(){
        return alive;
    }

    /**
     * @return 2d Array mit allen Koordinaten der einzelnen Schlangenteile.
     */
    public int[][] getParts() {
        // Arraylist zu 2d Array konvertieren, für einfacheres Handling
        int[][] new_array = new int[parts.size()][];
        for (int i = 0; i < parts.size(); i++) {
            new_array[i] = parts.get(i);
        }
        return new_array;
    }
}