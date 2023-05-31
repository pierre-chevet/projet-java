import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//import java.util.Timer.cancel;

public class JPanelAccueil extends JPanel {
    public JPanelAccueil(Utilisateur utilisateur, CollectionQuestion collectionQuestion){



        JTextField jTextField = new JTextField();
        add(jTextField);


        JButton jButtonSolo =  new JButton("Créer une partie Solo");
        JButton jButtonEquipe =  new JButton("Créer une partie Equipe");
        add(jButtonSolo);
        add(jButtonEquipe);

        jButtonSolo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAll();

                PartieSolo partieSolo = new PartieSolo(1,2);
                add(new JPanelPartieSolo(utilisateur,collectionQuestion, partieSolo));
                repaint();
                revalidate();
            }
        });

        jButtonEquipe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAll();

                PartieEquipe partieEquipe = new PartieEquipe(1,2, VersionPartie.VERSION1);
                add(new JPanelPartieEquipe(utilisateur,collectionQuestion, partieEquipe));
                repaint();
                revalidate();
            }
        });



    }


}
