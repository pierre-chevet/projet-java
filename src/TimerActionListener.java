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

    public void actionPerformed() {
        jPanelQuestion.removeAll();
        Timer timer = new Timer(10,this);
        ValiderActionListener.actionValider(timer, false, partie, question, collectionQuestion, jPanelQuestion, collectionPartie);
        timer.start();
        jPanelQuestion.revalidate();
        jPanelQuestion.repaint();

    }

    public JPanelQuestion getjPanel() {
        return jPanel;
    }

    public void setBoutonRadioValiderActionListener(BoutonRadioValiderActionListener boutonRadioValiderActionListener) {
        this.boutonRadioValiderActionListener = boutonRadioValiderActionListener;
    }

    public void setCasesValiderActionListener(CasesValiderActionListener casesValiderActionListener) {
        this.casesValiderActionListener = casesValiderActionListener;
    }
}
