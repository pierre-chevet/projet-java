import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

public class JPanelAdminUsers extends JPanel{
    private CollectionUtilisateur collectionUtilisateur;
    private JButton jButtonAjout;

    /*
    * Ce JPanel s'occupe de gérer la collection d'utilisateurs
    * */
    public JPanelAdminUsers(CollectionUtilisateur collectionUtilisateur){

        this.collectionUtilisateur = collectionUtilisateur;
        JPanel current = this;
        jButtonAjout = new JButton("Ajouter un utilisateur");

        // Interface Ajout utilisateur
        jButtonAjout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame jFrame = new JFrame("Ajouter un utilisateur");
                jFrame.getContentPane().setLayout(new GridLayout(4,1));
                JTextField nom = new JTextField("Nom");
                JTextField login = new JTextField("Login");
                JTextField password = new JTextField("Password");

                JButton saveButton = new JButton("Enregistrer");

                jFrame.getContentPane().add(nom);
                jFrame.getContentPane().add(login);
                jFrame.getContentPane().add(password);
                jFrame.getContentPane().add(saveButton);


                saveButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        Utilisateur utilisateur = new Utilisateur(nom.getText(), login.getText(), password.getText());
                        collectionUtilisateur.ajouterUtilisateur(utilisateur);
                        System.out.println(collectionUtilisateur);
                        current.revalidate();
                        current.repaint();
                        showUsers();
                        jFrame.dispose();
                    }
                });


                jFrame.setSize(400,500);
                jFrame.setVisible(true);
                jFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);



            }
        });








        showUsers();




    }


    /*
    * Affiche les utilisateurs
     */
    public void showUsers(){

        JPanel current = this;
        HashMap<String, Utilisateur> utilisateurHashMap = collectionUtilisateur.getUtilisateurs();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        removeAll();
        add(jButtonAjout);
        for(String clef : utilisateurHashMap.keySet()){
            System.out.println(clef+" "+utilisateurHashMap.get(clef));

            JPanel jPanel = new JPanel(new GridLayout(1,2));
            jPanel.add(new JLabel(clef));
            JButton jButton = new JButton("Supprimer");
            jPanel.add(jButton);
            add(jPanel);

            // Supprime l'utilisateur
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
