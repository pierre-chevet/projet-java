import javax.swing.*;
import java.awt.event.ActionEvent;


public class TimerActionListener {
    private JPanel jPanel;
    private CollectionQuestion collectionQuestion;
    public TimerActionListener(JPanel jPanel, CollectionQuestion collectionQuestion){
        this.jPanel = jPanel;
        this.collectionQuestion = collectionQuestion;
    }

    public void actionPerformed() {
        jPanel.removeAll();
        jPanel.revalidate();
        jPanel.repaint();

    }
}
