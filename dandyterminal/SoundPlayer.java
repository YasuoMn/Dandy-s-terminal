package dandyterminal;

import java.io.File;
import javax.sound.sampled.*;

public class SoundPlayer {
    private Clip clip;
    private boolean isPlaying;

    private static SoundPlayer instance;

    private SoundPlayer() {
        this.isPlaying = false;
    }

    public static synchronized SoundPlayer getInstance() {
        if (instance == null) {
            instance = new SoundPlayer();
        }
        return instance;
    }

    public void playSound(String audioFilePath) {
        try {
            File audioFile = new File(audioFilePath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            isPlaying = true;

            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    isPlaying = false;
                    clip.close();
                }
            });

            clip.start();

            while (isPlaying) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    isPlaying = false;
                }
            }

            audioStream.close();
        } catch (Exception e) {
        // nothing            
            isPlaying = false;
        }
    }
}
