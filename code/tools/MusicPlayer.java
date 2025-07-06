package code.tools;

import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class MusicPlayer {
    /**
     * Spielt Musikdatei (Dateiformate nur .wav oder .au) von angegebenen Pfad ab.
     * @param relativeFilePath Dateipfad relativ zur eigenen Position.
     * @param looping ob Clip nur einmal oder immer wiederholend abgespielt werden soll.
     * @return den spielenden {@code Clip}.
     */
    public static Clip playMusic(String relativeFilePath, boolean looping) {
        try {
            // Audiodatei als Clip öffnen
            File soundFile = new File(relativeFilePath); // Path to your audio file
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            if (looping) {
                // Musik in loop spielen
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            }
            else {
                clip.start();
            }
            return clip;

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
            return null;
        }
    }
    /**
     * Spielt Musikdatei (Dateiformate nur .wav oder .au) von angegebenen Pfad ab.
     * Überladung der playMusic Methode zum einfachen Abspielen der Musik ohne loop.
     * @param relativeFilePath Dateipfad relativ zur eigenen Position.
     * @return den spielenden {@code Clip}.
     */
    public static Clip playMusic(String relativeFilePath){
        return playMusic(relativeFilePath, false);
    }
}
