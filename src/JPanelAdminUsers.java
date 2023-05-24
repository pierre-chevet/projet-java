import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

public class JPanelAdminUsers extends JPanel{
    public JPanelAdminUsers(CollectionUtilisateur collectionUtilisateur){

        JPanel current = this;
        JButton jButtonAjout = new JButton("Ajouter un utilisateur");
        add(jButtonAjout);

        jButtonAjout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame jFrame = new JFrame("Ajouter un utilisateur");
                JTextField login = new JTextField();
                JTextField password = new JTextField();
                jFrame.add(login);
                jFrame.add(password);

                jFrame.setSize(400,500);
                jFrame.setVisible(true);
                jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


            }
        });









        HashMap<String, Utilisateur> utilisateurHashMap = collectionUtilisateur.getUtilisateurs();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        for(String clef : utilisateurHashMap.keySet()){
            System.out.println(clef+" "+utilisateurHashMap.get(clef));

            JPanel jPanel = new JPanel(new GridLayout(1,2));
            jPanel.add(new JLabel(clef));
            JButton jButton = new JButton("Supprimer");
            jPanel.add(jButton);
            add(jPanel);

            jButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.out.println(e.getSource() );
                    collectionUtilisateur.supprimerUtilisateur(clef);
                    current.remove(jPanel);

                    System.out.println(collectionUtilisateur);
                    current.revalidate();
                    current.repaint();
                }
            });



        }




    }


}
