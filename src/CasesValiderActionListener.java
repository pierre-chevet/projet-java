import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class CasesValiderActionListener implements ActionListener {
    private CollectionQuestion collectionQuestion;
    private JPanelQuestion jPanelQuestion;
    private Question question;
    private ArrayList<JCheckBox> cases;
    private Timer timer;
    private Partie partie;
    public CasesValiderActionListener(Partie partie,Question question, ArrayList<JCheckBox> cases, Timer timer, JPanelQuestion jPanelQuestion, CollectionQuestion collectionQuestion){
        this.question = question;
        this.cases = cases;
        this.timer = timer;
        this.partie = partie;
        this.jPanelQuestion = jPanelQuestion;
        this.collectionQuestion = collectionQuestion;
    }
    public void actionPerformed(ActionEvent e){
        ArrayList<Proposition> propositions = question.getPropositions();
        boolean valCorrespond = true;
        Iterator<Proposition> itChoix = propositions.iterator();
        Iterator<JCheckBox> itJCheckBox= cases.iterator();
        Proposition c;
        JCheckBox jcb;
        while(itChoix.hasNext() && itJCheckBox.hasNext()){
            c = itChoix.next();
            jcb = itJCheckBox.next();
            valCorrespond = valCorrespond && (jcb.isSelected() == c.isBonne_reponse());
        }
        timer.interrupt();
        System.out.println("valCorrespond = " + valCorrespond);
        if(valCorrespond){
            if(partie.getClass() == PartieSolo.class){
                PartieSolo partieSolo = (PartieSolo)partie;
                partieSolo.setScore(partieSolo.getScore()+ question.getScore());
            }
            else{
                PartieEquipe partieEquipe = (PartieEquipe) partie;
                if(partieEquipe.getEquipeActuelle() == 'A'){
                    partieEquipe.setScoreA((partieEquipe.getScoreA() + question.getScore()));
                    partieEquipe.setEquipeActuelle('B');
                }
                else{
                    partieEquipe.setScoreB(partieEquipe.getScoreB() + question.getScore());
                    partieEquipe.setEquipeActuelle('A');
                }
            }
        }
        else {
            System.out.println("RATÉ!!");
            if(question.isMalus()) {
                int scoreQuestion = question.getScore();
                if (partie.getClass() == PartieSolo.class) {
                    PartieSolo partieSolo = (PartieSolo) partie;
                    int ancienScorePartie = partieSolo.getScore();
                    if (ancienScorePartie - scoreQuestion >= 0) {
                        partieSolo.setScore(ancienScorePartie - scoreQuestion);
                        System.out.println("Nouveau score : " + partieSolo.getScore());
                    }
                }
                else{
                    PartieEquipe partieEquipe = (PartieEquipe) partie;
                    if(partieEquipe.getEquipeActuelle() == 'A' && partieEquipe.getScoreA() - scoreQuestion >=0){
                        //partieEquipe.setScoreA(partieEquipe.getScoreA() - scoreQuestion);
                        System.out.println("Nouveau score : " + partieEquipe.getScoreA());
                    }
                    else if(partieEquipe.getScoreB() - scoreQuestion >=0){
                        //partieEquipe.setScoreB(partieEquipe.getScoreB() - scoreQuestion);
                        System.out.println("Nouveau score : " + partieEquipe.getScoreB());
                    }
                }
            }
            PartieEquipe partieEquipe = (PartieEquipe) partie;
            VersionPartie versionPartie = partieEquipe.getVersionPartie();
            if (versionPartie == VersionPartie.VERSION1){
                partieEquipe.changeEquipe(); //Change l'équipe ('A' vers 'B' et inversement)
                System.out.println("CHANGEMENT D'ÉQUIPE");
            }
            JFrame jf = new JFrame();
            JOptionPane.showMessageDialog(jf,"Rattrapez-vous à la suivante !!", "Mauvaise Réponse :\"(",JOptionPane.PLAIN_MESSAGE);
        }

        if(partie.getQuestionPartie().size() < partie.getNb_questions()){
            Timer nouvTimer = new Timer(10, timer.getTimerActionListener());
            int nouvIndice = collectionQuestion.getQuestion(question.getNiveau_difficulte(),question.getTheme(),partie.getQuestionPartie());
            System.out.println("INDICE "+ nouvIndice);
            jPanelQuestion.afficheQuestion(nouvIndice, nouvTimer);
            partie.ajouterQuestionPartie(nouvIndice);
        } else {
            jPanelQuestion.removeAll();
            jPanelQuestion.add(new JLabel("Fin de partie"));
            if(partie.getClass() == PartieSolo.class){
                PartieSolo partieSolo = (PartieSolo) partie;
                jPanelQuestion.add(new JLabel("Score : " + String.valueOf(partieSolo.getScore())));
            }
            else{
                PartieEquipe partieEquipe = (PartieEquipe) partie;
                jPanelQuestion.add(new JLabel("Score de l'équipe A : " + String.valueOf(partieEquipe.getScoreA())));
                jPanelQuestion.add(new JLabel("Score de l'équipe B : " + String.valueOf(partieEquipe.getScoreB())));
            }
            System.out.println("Fin de partie");
            jPanelQuestion.repaint();
            jPanelQuestion.revalidate();
        }
    }
}
