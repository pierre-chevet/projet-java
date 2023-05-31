import javax.swing.*;
import java.awt.event.ActionEvent;


public class TimerActionListener {
    private JPanelQuestion jPanel;
    private Partie partie;
    private Question question;
    private JPanelQuestion jPanelQuestion;
    private CollectionPartie collectionPartie;
    private CollectionQuestion collectionQuestion;

    private BoutonRadioValiderActionListener boutonRadioValiderActionListener;
    private CasesValiderActionListener casesValiderActionListener;

    /*
    * On appellera le Timer avec cet ActionListener qui contient les informations nécessaires au passage vers une autre question
    * */
    public TimerActionListener( Partie partie, Question question, JPanelQuestion jPanelQuestion, CollectionPartie collectionPartie, CollectionQuestion collectionQuestion) {
        this.partie = partie;
        this.question = question;
        this.jPanelQuestion = jPanelQuestion;
        this.collectionPartie = collectionPartie;
        this.collectionQuestion = collectionQuestion;
    }

    public TimerActionListener(JPanelQuestion jPanel, CollectionQuestion collectionQuestion){
        this.jPanel = jPanel;
        this.collectionQuestion = collectionQuestion;
    }

    /*
    * Action réalisée lors de la fin du timer*/
    public void actionPerformed() {
        jPanelQuestion.removeAll();
        Timer timer = new Timer(10,this);
        ValiderActionListener.actionValider(timer, false, partie, question, collectionQuestion, jPanelQuestion, collectionPartie);
        //Si le compteur arrive à 0, la réponse n'est pas valable (d'où le false).
        timer.start();
        jPanelQuestion.revalidate();
        jPanelQuestion.repaint();

    }

    /*
    * Renvoie le JPanel de la question en cours
     */
    public JPanelQuestion getjPanel() {
        return jPanel;
    }

}
