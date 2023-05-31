import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class JPanelPartieEquipe extends JPanel {
    public JPanelPartieEquipe(Utilisateur utilisateur,CollectionQuestion collectionQuestion, PartieEquipe partieEquipe, CollectionPartie collectionPartie, ArrayList<Theme> themes){
        super.setBounds(40,50,150,150);
        super.setBackground(Color.black);

        ButtonGroup typePartie = new ButtonGroup();
        JRadioButton type1 = new JRadioButton("Type 1");
        type1.setActionCommand("type1");
        JRadioButton type2 = new JRadioButton("Type 2");
        type2.setActionCommand("type2");
        typePartie.add(type1);
        typePartie.add(type2);
        /*this.add(type1);
        super.add(type2);*/


        JPanelQuestion jPanelQuestion = new JPanelQuestion(partieEquipe, collectionQuestion, collectionPartie);


        int nouvIndice = collectionQuestion.getQuestion(partieEquipe.getDifficulte(),themes,partieEquipe.getQuestionPartie());

        TimerActionListener timerActionListener =new TimerActionListener(partieEquipe, collectionQuestion.getQuestion(nouvIndice), jPanelQuestion, collectionPartie, collectionQuestion);

        Timer t = new Timer(10, timerActionListener);
        t.start();
        jPanelQuestion.afficheQuestion(nouvIndice,t);
        partieEquipe.ajouterQuestionPartie(nouvIndice);


        this.add(jPanelQuestion);





        super.revalidate();
        super.repaint();

    }
}
