import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class JPanelPartieSolo extends JPanel {
    /*
    * Ce JPanel créé le TimerActionListener, le jPanelQuestion et gère la demande d'indice de nouvelle question
    * */
    public JPanelPartieSolo(Utilisateur utilisateur, CollectionQuestion collectionQuestion, PartieSolo partieSolo, CollectionPartie collectionPartie, ArrayList<Theme> themesChoisis){
        this.setBounds(40,50,150,150);
        this.setBackground(Color.green);

        int nouvIndice = collectionQuestion.getQuestion(partieSolo.getDifficulte(),themesChoisis,partieSolo.getQuestionPartie());


        JPanelQuestion jPanelQuestion = new JPanelQuestion(partieSolo, collectionQuestion, collectionPartie);
        TimerActionListener timerActionListener =new TimerActionListener(partieSolo, collectionQuestion.getQuestion(nouvIndice), jPanelQuestion, collectionPartie, collectionQuestion);


        Timer t = new Timer(10, timerActionListener);
        t.start();
        jPanelQuestion.afficheQuestion(nouvIndice,t);
        partieSolo.ajouterQuestionPartie(nouvIndice);


        this.add(jPanelQuestion);

    }
}
