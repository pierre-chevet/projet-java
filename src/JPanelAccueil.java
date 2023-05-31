import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
//import java.util.Timer.cancel;

public class JPanelAccueil extends JPanel {
    /*
    * JPanel d'accueil pour l'utilisateur
    * */
    public JPanelAccueil(Utilisateur utilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie){



        // Affichage des parties précédentes
        // à améliorer
        HashMap<Integer,Partie> collectionPartieHashMap = collectionPartie.getParties();

            JButton jButton = new JButton("Réessayer");
        for(Integer clef : collectionPartieHashMap.keySet()) {
            Partie p = collectionPartieHashMap.get(clef);
            System.out.println(clef + " " +p);

            JPanel jPanel = new JPanel(new GridLayout(1, 2));
            if(p.getClass() == PartieEquipe.class){
                PartieEquipe partieEquipe = (PartieEquipe) p;
                jPanel.add(new JLabel("Equipe A : " +partieEquipe.getScoreA() + ", Equipe B : " +partieEquipe.getScoreA() ));
            } else {
                PartieSolo partieSolo = (PartieSolo) p;
                jPanel.add(new JLabel("Mon Score : " +partieSolo.getScore()  ));

                jButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {

                    }
                });
            }


            //jPanel.add(jButton);
            add(jPanel);
        }



        // Boutons création Parties
        JButton jButtonSolo =  new JButton("Créer une partie Solo");
        JButton jButtonEquipe =  new JButton("Créer une partie Equipe");
        add(jButtonSolo);
        add(jButtonEquipe);

        jButtonSolo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAll();

                add(new JPanelPartieSoloParam(utilisateur, collectionQuestion, collectionPartie));

                repaint();
                revalidate();
            }
        });

        jButtonEquipe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAll();
                add(new JPanelPartieEquipeParam(utilisateur, collectionQuestion, collectionPartie));

                repaint();
                revalidate();
            }
        });




    }


}
