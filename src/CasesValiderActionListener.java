import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class CasesValiderActionListener implements ActionListener { //Cette classe permet de vérifier si l'utilisateur a répondu correctement à la question dans le cas d'un QCM.
    private CollectionQuestion collectionQuestion;
    private CollectionPartie collectionPartie;
    private JPanelQuestion jPanelQuestion;
    private Question question;
    private ArrayList<JCheckBox> cases;
    private Timer timer;
    private Partie partie;

    public CasesValiderActionListener(Partie partie, Question question, ArrayList<JCheckBox> cases, Timer timer, JPanelQuestion jPanelQuestion, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie) {
        this.question = question;
        this.cases = cases;
        this.timer = timer;
        this.partie = partie;
        this.jPanelQuestion = jPanelQuestion;
        this.collectionQuestion = collectionQuestion;
        this.collectionPartie = collectionPartie;
    }

    public void actionPerformed(ActionEvent e) { //Appui sur le bouton valider dans le cas d'un QCM.
        nouvelleQuestion();
    }

    public void nouvelleQuestion() {
        ArrayList<Proposition> propositions = question.getPropositions();
        boolean valCorrespond = true; //Indique si la question a été correctement répondue.
        Iterator<Proposition> itChoix = propositions.iterator();
        Iterator<JCheckBox> itJCheckBox = cases.iterator();
        Proposition c;
        JCheckBox jcb;
        while (itChoix.hasNext() && itJCheckBox.hasNext()) { //Double parcours des cases et des propositions. Les cases validées doivent correspondre aux propositions valides.
            c = itChoix.next();
            jcb = itJCheckBox.next();
            valCorrespond = valCorrespond && (jcb.isSelected() == c.isBonne_reponse()); //La réponse n'est validée que si toutes les cases correspondent.
        }
        //On sait maintenant si la question a été bien répondue.
        ValiderActionListener.actionValider(timer, valCorrespond, partie, question, collectionQuestion, jPanelQuestion, collectionPartie);
        //Dans le ValiderActionListener, on effectue toutes les opérations relatives au choix d'une nouvelle question (si la partie ne s'arrête pas).
        //Cette classe est commune aux boutons radio et aux cases à valider : permet de factoriser le code.}
    }

    public ArrayList<JCheckBox> getCases() {
        return cases;
    }
}
