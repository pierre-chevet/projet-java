import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class BoutonRadioValiderActionListener implements ActionListener{ //Cette classe permet de vérifier si l'utilisateur a répondu correctement à la question dans le cas d'un QCU.
    private CollectionQuestion collectionQuestion;
    private CollectionPartie collectionPartie;
    private JPanelQuestion jPanelQuestion;
    private Question question;
    private ArrayList<JRadioButton> boutonsRadio;
    private Timer timer;
    private Partie partie;
    public BoutonRadioValiderActionListener(Partie partie, Question question, ArrayList<JRadioButton> boutonsRadio, Timer timer, JPanelQuestion jPanelQuestion, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie){
        this.question = question;
        this.boutonsRadio = boutonsRadio;
        this.timer =timer;
        this.partie = partie;
        this.jPanelQuestion = jPanelQuestion;
        this.collectionQuestion = collectionQuestion;
        this.collectionPartie = collectionPartie;

    }
    public void actionPerformed(ActionEvent e) { //Appui sur le bouton valider dans le cas d'un QCU.
        nouvelleQuestion();
    }

    public void nouvelleQuestion(){
        ArrayList<Proposition> propositions = question.getPropositions(); //Récupération des propositions.
        boolean valCorrespond = true; //valCorrespond indique si l'utilisateur a bien répondu.
        Iterator<Proposition> itChoix = propositions.iterator();
        Iterator<JRadioButton> itJRadioButton = boutonsRadio.iterator();
        Proposition c;
        JRadioButton jrb;
        while (itChoix.hasNext() && itJRadioButton.hasNext()) { //Double parcours de liste. On regarde si les boutons validés correspondent aux bonnes réponses (une seule bonne réponse pour les boutons radio).
            c = itChoix.next();
            jrb = itJRadioButton.next();
            valCorrespond = valCorrespond && (jrb.isSelected() == c.isBonne_reponse()); //Tous les boutons doivent correspondre.
        }
        //On sait maintenant si la question a été bien répondue.
        ValiderActionListener.actionValider(timer, valCorrespond, partie, question, collectionQuestion, jPanelQuestion, collectionPartie);
        //Dans le ValiderActionListener, on effectue toutes les opérations relatives au choix d'une nouvelle question (si la partie ne s'arrête pas).
        //Cette classe est commune aux boutons radio et aux cases à valider : permet de factoriser le code.
    }

    public ArrayList<JRadioButton> getBoutonsRadio() {
        return boutonsRadio;
    }
}

