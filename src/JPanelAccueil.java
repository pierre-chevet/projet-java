import javax.swing.*;
//import java.util.Timer.cancel;

public class JPanelAccueil extends JPanel {
    public JPanelAccueil(Utilisateur utilisateur, CollectionQuestion collectionQuestion){


        JPanelQuestion jPanelQuestion = new JPanelQuestion();
        TimerActionListener timerActionListener =new TimerActionListener(jPanelQuestion, collectionQuestion);
        Timer t = new Timer(10, timerActionListener);
        t.start();
        jPanelQuestion.afficheQuestion(0,collectionQuestion,t);

        this.add(jPanelQuestion);


    }
}
