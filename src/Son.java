import javax.sound.sampled.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Son extends Thread{
    private String name;

    public Son(String name) {
        this.name = name;
    }

    public void run(){
        try{
            File audioFile = new File("son/" + name + ".wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            AudioFormat format = audioStream.getFormat();
            DataLine.Info info = new DataLine.Info(Clip.class, format);
            Clip audioClip = (Clip) AudioSystem.getLine(info);
            audioClip.open(audioStream);
            audioClip.start();
            while(audioClip.getFramePosition()<audioClip.getFrameLength()){

            }
            audioClip.close();
            audioStream.close();
        }
        catch(UnsupportedAudioFileException| IOException| LineUnavailableException e){
            e.printStackTrace();
        }
    }
}
