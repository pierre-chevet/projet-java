
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;

public class JPanelQuestion extends JPanel { //Cette classe s'occupe de l'affichage de la question
    private Partie partie;
    private CollectionQuestion collectionQuestion;
    private CollectionPartie collectionPartie;
    public JPanelQuestion(Partie partie, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie){
        this.partie = partie;
        this.collectionQuestion = collectionQuestion;
        this.collectionPartie = collectionPartie;
        super.setBounds(100, 100, 300, 200);
        super.setLayout(new GridBagLayout());
    }
    public void afficheQuestion(int indice, Timer timer){
        this.removeAll();

        try{
            Question q = collectionQuestion.getQuestion(indice); //Récupération de la question associée à l'indice.

            //System.out.println(q);
            JPanel jpTitre =new JPanel(new FlowLayout());  //Ajout du titre de la fenêtre.
            jpTitre.add(new JLabel(q.getTitre()));
            this.add(jpTitre);
            this.add(new JLabel(q.getTheme().getNom()));
            ArrayList<Proposition> alc = q.getPropositions(); //On récupère les propositions (choix) associés à la question.

            //System.out.println(alc);
            Iterator<Proposition> iter = alc.iterator();
            Proposition ch;
            this.setLayout(new GridLayout(2,1)); //Création d'une grille.
            JPanel jPanel = new JPanel(new GridLayout(2,2));
            //System.out.println(q.isUnique());
            
            if(q.isUnique()) { //La question n'a qu'une seule proposition valide (QCU).
                ArrayList<JRadioButton> aljrb = new ArrayList<>(); //On utilise dans ce cas des boutons radio.
                ButtonGroup groupe = new ButtonGroup();
                JRadioButton jrb;
                while (iter.hasNext()) { //On parcourt l'ensemble des propositions.
                    ch = iter.next();
                    //System.out.println(ch);
                    jrb = new JRadioButton(ch.getTexte()); //On crée un bouton dont le texte est celui de la proposition.
                    aljrb.add(jrb);  //On ajoute le bouton à la liste des boutons.
                    groupe.add(jrb); //On ajoute le bouton au groupe.
                    jPanel.add(jrb); //On ajoute la liste des boutons groupés au jPanel.
                }
                this.add(jPanel); //Affichage du jPanel.
                JButton valider = new JButton("Valider");
                this.add(valider); //Ajout du bouton valider.
                BoutonRadioValiderActionListener instance = new BoutonRadioValiderActionListener(partie, q,aljrb, timer,this, collectionQuestion, collectionPartie);
                //ActionListener sur le bouton valider : si ce bouton est pressé, le jeu passe à la question suivante.
                valider.addActionListener(instance);
            }
            else { //La question possède plusieurs propositions valides : il s'agit d'un QCM.
                ArrayList<JCheckBox> aljcb = new ArrayList<>(); //On utilise dans ce cas des cases à choix multiples.
                JCheckBox jcb;
                while (iter.hasNext()) { //On parcourt la liste des propositions.
                    ch = iter.next();
                    //System.out.println(ch);
                    jcb = new JCheckBox(ch.getTexte()); //On crée une case dont le texte est celui de la proposition associée.
                    aljcb.add(jcb); //Ajout à la liste de cases.
                    jPanel.add(jcb); //Ajout au jPanel.
                }
                this.add(jPanel);  //Le jPanel est affiché.
                JButton valider = new JButton("Valider");
                this.add(valider); //Création du bouton pour valider la réponse.
                CasesValiderActionListener instance = new CasesValiderActionListener(partie,q,aljcb, timer, this, collectionQuestion, collectionPartie);
                //ActionListener sur le bouton valider : si ce bouton est pressé, le jeu passe à la question suivante.
                valider.addActionListener(instance);
            }
            if (partie.getClass() == PartieEquipe.class) { //Dans le cas d'une partie en équipe, il est utile de savoir quelle équipe doit répondre à la question.
                PartieEquipe partieEquipe = (PartieEquipe) partie;
                JLabel nomEquipe = new JLabel("L'équipe " + String.valueOf(partieEquipe.getEquipeActuelle()) + " répond à la question.");
                this.add(nomEquipe);
            }
        }
        catch(Exception e){
            System.out.println("Impossible de récupérer la question à l'indice " + indice);
        }

        this.repaint();
        this.revalidate();
    }

    /*
    panel.setBounds(40,50,150,150);
    panel.setBackground(Color.lightGray);*/
}
