import javax.swing.*;

/*
* Ensemble des actions à réaliser une fois que l'on connait le résultat de la question.
* */
public class ValiderActionListener {
    //La méthode actionValider s'occupe d'afficher le résultat de la question (déjà calculé), de mettre à jour les scores, de changer d'équipe en cas d'échec dans certains modes multi-équipes.
    public static void actionValider(Timer timer, boolean valCorrespond, Partie partie, Question question, CollectionQuestion collectionQuestion, JPanelQuestion jPanelQuestion, CollectionPartie collectionPartie){
        timer.interrupt(); //Question répondue : interruption du compte à rebours.
        System.out.println("valCorrespond = " + valCorrespond);
        if(valCorrespond){ //Question correctement répondue.
            System.out.println("Bonne réponse ! Votre nouveau score est :");

            Son s = new Son("applaudissements");
            s.start();

            if(partie.getClass() == PartieSolo.class){ //S'il s'agit d'une partie solo
                PartieSolo partieSolo = (PartieSolo)partie;
                partieSolo.setScore(partieSolo.getScore()+ question.getScore()); //Alors le score du joueur est incrémenté.
                System.out.println(partieSolo.getScore());
            }
            else{ //ALors il s'agit d'une partie par équipes (2 équipes).
                PartieEquipe partieEquipe = (PartieEquipe) partie; //On incrémente le score de l'équipe qui a répondu à la question.
                if(partieEquipe.getEquipeActuelle() == 'A'){
                    partieEquipe.setScoreA((partieEquipe.getScoreA() + question.getScore()));
                    System.out.println(partieEquipe.getScoreA());
                }
                else{
                    partieEquipe.setScoreB(partieEquipe.getScoreB() + question.getScore());
                    System.out.println(partieEquipe.getScoreB());
                }
            }
        }
        else { //Il s'agit d'une mauvaise réponse.
            System.out.println("RATÉ!!");
            if (question.isMalus()) { //Si la question possède un malus alors il faut le gérer.
                int scoreQuestion = question.getScore();
                if (partie.getClass() == PartieSolo.class) { //Cas d'une partie solo.
                    PartieSolo partieSolo = (PartieSolo) partie;
                    int ancienScorePartie = partieSolo.getScore();
                    if (ancienScorePartie - scoreQuestion >= 0) {
                        partieSolo.setScore(ancienScorePartie - scoreQuestion); //On applique le malus tant que le score reste positif.
                        System.out.println("Nouveau score : " + partieSolo.getScore());
                    }
                } else { //Malus pour l'équipe qui a mal répondu dans le cas d'un jeu par équipes. Le score doit rester positif.
                    PartieEquipe partieEquipe = (PartieEquipe) partie;
                    if (partieEquipe.getEquipeActuelle() == 'A' && partieEquipe.getScoreA() - scoreQuestion >=0) {
                        partieEquipe.setScoreA(partieEquipe.getScoreA() - scoreQuestion);
                        System.out.println("Nouveau score : " + partieEquipe.getScoreA());
                    } else if(partieEquipe.getScoreB() - scoreQuestion >=0){
                        partieEquipe.setScoreB(partieEquipe.getScoreB() - scoreQuestion);
                        System.out.println("Nouveau score : " + partieEquipe.getScoreB());
                    }
                }
            }
            if (partie.getClass() == PartieEquipe.class) { //Dans le cas d'un jeu par équipes, dans la version 1, il faut changer l'équipe qui répond aux questions s'il y a une mauvaise réponse.
                PartieEquipe partieEquipe = (PartieEquipe) partie;
                VersionPartie versionPartie = partieEquipe.getVersionPartie();
                if (versionPartie == VersionPartie.VERSION1) { //Version 1 du jeu par équipes.
                    partieEquipe.changeEquipe(); //Change l'équipe ('A' vers 'B' et inversement)
                    System.out.println("CHANGEMENT D'ÉQUIPE");
                }
            }
            JFrame jf = new JFrame(); //Dans tous les cas, affichage d'une boite de dialogue si mauvaise réponse.
            JOptionPane.showMessageDialog(jf,"Rattrapez-vous à la suivante !!", "Mauvaise Réponse :\"(",JOptionPane.PLAIN_MESSAGE);
        }
        if(partie.getQuestionPartie().size() < partie.getNb_questions()){ //Tant que la partie n'est pas terminée.
            int nouvIndice = collectionQuestion.getQuestion(question.getNiveau_difficulte(), partie.getThemes(),partie.getQuestionPartie());
            //On détermine la nouvelle question par son indice.
            System.out.println("INDICE "+ nouvIndice);
            TimerActionListener newTimerActionListener = new TimerActionListener(timer.getTimerActionListener().getjPanel(), collectionQuestion);
            Timer nouvTimer = new Timer(10, newTimerActionListener);
            //On crée un nouveau timer pour le décompte de la future question.
            jPanelQuestion.afficheQuestion(nouvIndice, nouvTimer); //On affiche la prochaine question.
            partie.ajouterQuestionPartie(nouvIndice); //On garde la mémoire de la prochaine question (pour éviter de la reprendre par la suite).
        } else { //Sinon fin de partie.
            jPanelQuestion.removeAll(); //On enlève tous les éléments du jPanel.
            jPanelQuestion.add(new JLabel("Fin de partie"));
            if(partie.getClass() == PartieSolo.class){ //On affiche le score de la partie (cas solo).
                PartieSolo partieSolo = (PartieSolo) partie;
                jPanelQuestion.add(new JLabel("Score : " + String.valueOf(partieSolo.getScore())));
            }
            else{ //On affiche les scores de 2 équipes (cas par équipes).
                PartieEquipe partieEquipe = (PartieEquipe) partie;
                jPanelQuestion.add(new JLabel("Score de l'équipe A : " + String.valueOf(partieEquipe.getScoreA())));
                jPanelQuestion.add(new JLabel("Score de l'équipe B : " + String.valueOf(partieEquipe.getScoreB())));
            }
            System.out.println("Fin de partie");
            collectionPartie.ajouterPartie(partie); //On enregistre la partie.
            jPanelQuestion.repaint();
            jPanelQuestion.revalidate(); //Mise à jour du jPanel.
        }
    }
}

