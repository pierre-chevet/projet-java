import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JPanelPartieSoloParam extends JPanel {
    public JPanelPartieSoloParam(Utilisateur utilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie){

        setLayout(new GridLayout(2,2));
        JTextField nbQuestion = new JTextField();

        add(nbQuestion);
        
        JButton jButtonSolo =  new JButton("Démarrer");
        add(jButtonSolo);


        jButtonSolo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAll();

                try{
                    PartieSolo partieSolo = new PartieSolo(1,Integer.parseInt(nbQuestion.getText() ));
                    //collectionPartie.ajouterPartie(partieSolo);
                    add(new JPanelPartieSolo(utilisateur,collectionQuestion, partieSolo));
                } catch(NumberFormatException er){
                    er.printStackTrace();

                }


                repaint();
                revalidate();
            }
        });


    }
}
