import javax.swing.*;

public class JPanelAccueil extends JPanel {
    public JPanelAccueil(Utilisateur utilisateur, CollectionQuestion collectionQuestion){

        JPanelQuestion jPanelQuestion = new JPanelQuestion();
        jPanelQuestion.afficheQuestion(0,collectionQuestion);
        this.add(jPanelQuestion);
    }
}
