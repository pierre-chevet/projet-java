import javax.swing.*;
import java.awt.event.ActionEvent;


public class TimerActionListener {
    private JPanelQuestion jPanel;
    private CollectionQuestion collectionQuestion;
    public TimerActionListener(JPanelQuestion jPanel, CollectionQuestion collectionQuestion){
        this.jPanel = jPanel;
        this.collectionQuestion = collectionQuestion;
    }

    public void actionPerformed() {
        jPanel.removeAll();
        Timer timer = new Timer(10,this);
        jPanel.afficheQuestion(1,collectionQuestion,timer);
        timer.start();
        jPanel.revalidate();
        jPanel.repaint();

    }

}
