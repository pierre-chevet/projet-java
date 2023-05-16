import javax.sound.sampled.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Son {
    /*AudioInputStream audioIn = AudioSystem.getAudioInputStream(new File("applaudissements.wav"));
    audioIn.read();*/
    /*InputStream in = new FileInputStream(Filename);
    // Create an AudioStream object from the input stream.
    AudioStream as = new AudioStream(in);
    // Use the static class member "player" from class AudioPlayer to play
    // clip.
    AudioPlayer.player.start(as);
    // Similarly, to stop the audio.
    AudioPlayer.player.stop(as);*/
    /*boolean isPlaybackCompleted;

    @Override
    public void update(LineEvent event) {
        if (LineEvent.Type.START == event.getType()) {
            System.out.println("Playback started.");
        } else if (LineEvent.Type.STOP == event.getType()) {
            isPlaybackCompleted = true;
            System.out.println("Playback completed.");
        }
    }*/
    void getSon(String nomSon) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        File audioFile = new File("son/" + nomSon + ".wav");
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
        AudioFormat format = audioStream.getFormat();
        DataLine.Info info = new DataLine.Info(Clip.class, format);
        Clip audioClip = (Clip) AudioSystem.getLine(info);
        audioClip.open(audioStream);
        audioClip.start();
        while(audioClip.getFramePosition()<audioClip.getFrameLength()){}
        audioClip.close();
        audioStream.close();
    }
    public Son() throws UnsupportedAudioFileException, IOException {
    }
}
