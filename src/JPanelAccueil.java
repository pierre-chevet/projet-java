import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//import java.util.Timer.cancel;

public class JPanelAccueil extends JPanel {
    public JPanelAccueil(Utilisateur utilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie){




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
