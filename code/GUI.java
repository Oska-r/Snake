package code;

import javax.sound.sampled.Clip;
import javax.swing.*;

import code.tools.*;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GUI extends JFrame {
    public static final int WIDTH = 500;
    private Clip backgroundmusic;
    
    private Grid grid;

    public GUI(Game game) {
        // Fenster einstellen
        setTitle("Snake");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Fenster zentrieren
        setLocationRelativeTo(null);
        setResizable(false);

        backgroundmusic = MusicPlayer.playMusic("Music/backgronundMusic.wav", true);

        grid = new Grid();
        grid.setMinimumSize(new Dimension(WIDTH, WIDTH));
        grid.setSize(WIDTH, WIDTH);
        grid.setPreferredSize(new Dimension(WIDTH, WIDTH));

        // grid dem Fenster hinzufügen
        add(grid);

        // Fenster sichtbar machen, sowie Elemente daraufpacken
        pack();
        setVisible(true);

        // Fenster fokussierbar machen um Listener richtig nutzen zu können
        setFocusable(true);

        // KeyListener um Tasteneingaben zu handeln
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int keyCode = e.getKeyCode();
                switch (keyCode) {
                    case KeyEvent.VK_W:
                    case KeyEvent.VK_UP:
                        game.setDirection(Direction.UP);
                        break;
                    case KeyEvent.VK_S:
                    case KeyEvent.VK_DOWN:
                        game.setDirection(Direction.DOWN);
                        break;
                    case KeyEvent.VK_A:
                    case KeyEvent.VK_LEFT:
                        game.setDirection(Direction.LEFT);
                        break;
                    case KeyEvent.VK_D:
                    case KeyEvent.VK_RIGHT:
                        game.setDirection(Direction.RIGHT);
                        break;
                    case KeyEvent.VK_ADD:
                        // Game wird schneller
                        game.setGameSpeed(game.getGameSpeed() - 50);
                        break;
                    case KeyEvent.VK_SUBTRACT:
                        // Game wird langsamer
                        game.setGameSpeed(game.getGameSpeed() + 50);
                        break;
                    default:
                        break;
                }
            }
        });        
    }

    /**
     * Malt Box an gegebenen Koordinaten mit gegebener Farbe.
     * @param xCoordinate
     * @param yCoordinate
     * @param color Farbe mit der die Box gefüllt wird.
     */
    public void drawBox(int xCoordinate, int yCoordinate, Color color) {
        grid.addSquare(xCoordinate, yCoordinate, color);

        // neu malen um Box anzuzeigen
        grid.repaint();
    }

    public void win(){
        ImageIcon gif = new ImageIcon("Images/winScreen.gif");

        getContentPane().removeAll();

        // neues Layout
        setLayout(new BorderLayout());
        JLabel label = new JLabel(gif);

        // Gif 2x hinzufügen um ganzen Screen zu füllen
        add(label, BorderLayout.CENTER);

        // Frame neu painten
        revalidate();
        repaint();
    }

    /**
     * Zum Ende des Spieles.
     * <p>
     * Spielt Deathscreen Gif, sowie 2 Soundeffekte.
     * <p>
     * Zeigt in Titel letzten Score an. 
     * <p>
     * Nach insgesamt 6 Sekunden wird das Spiel resettet.
     * @param game das Game selbst.
     */
    public void endGame(Game game) {
        String str = getTitle();
        String score;
        try {
            // Score aus Titel auslesen
            score = str.split(":")[1];
        } catch (ArrayIndexOutOfBoundsException e) {
            score = "No Score";
        }

        setTitle("Final Score: " + score);

        backgroundmusic.stop();
        MusicPlayer.playMusic("Music/boom.wav");

        // Load the GIF from the path
        ImageIcon gif = new ImageIcon("Images/deathscreen.gif");
        JLabel label = new JLabel(gif);
        JLabel label2 = new JLabel(gif);

        // bisherige Komponenten löschen
        getContentPane().removeAll();

        // neues Layout
        setLayout(new BorderLayout());

        // Gif 2x hinzufügen um ganzen Screen zu füllen
        add(label, BorderLayout.NORTH);
        add(label2, BorderLayout.SOUTH);

        // Frame neu painten
        revalidate();
        repaint();

        time.wait(1_000);
        Clip rauschen = MusicPlayer.playMusic("Music/rauschen.wav", true);
        time.wait(5_000);
        rauschen.stop();
        // Window löschen
        dispose();
    }
}
