import javax.swing.*;
import java.awt.*;

public class JPanelPartieSolo extends JPanel {
    public JPanelPartieSolo(Utilisateur utilisateur, CollectionQuestion collectionQuestion, PartieSolo partieSolo){
        this.setBounds(40,50,150,150);
        this.setBackground(Color.green);



        JPanelQuestion jPanelQuestion = new JPanelQuestion(partieSolo, collectionQuestion);
        TimerActionListener timerActionListener =new TimerActionListener(jPanelQuestion, collectionQuestion);


        Timer t = new Timer(10, timerActionListener);
        t.start();
        int nouvIndice = collectionQuestion.getQuestion(partieSolo.getDifficulte(),new Theme("Musique"),partieSolo.getQuestionPartie());
        jPanelQuestion.afficheQuestion(nouvIndice,t);
        partieSolo.ajouterQuestionPartie(nouvIndice);


        this.add(jPanelQuestion);

    }
}
