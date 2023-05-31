import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JPanelLogin extends JPanel {
    /*
    * Panel Login
    * */
    public JPanelLogin(Window window,Utilisateur[] utilisateurActif, CollectionUtilisateur collectionUtilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie)  {

            super.setBounds(40,50,150,150);
            super.setBackground(Color.darkGray);


        JPanel jPanelCompte = new JPanel(new GridLayout(2,2));

        // Login
        jPanelCompte.add(new JLabel("Login"));
        JTextField login = new JTextField();
        jPanelCompte.add(login);

        // Mot de passe
        jPanelCompte.add(new JLabel("Mot de passe"));
        JPasswordField passwordField = new JPasswordField();
        jPanelCompte.add(passwordField);

        // Interface générale
        JPanel  mainLogin = new JPanel(new GridLayout(3,1));
        mainLogin.add(new JLabel("SuperQuizz"));
        mainLogin.add(jPanelCompte);
        JButton jButton = new JButton("Se connecter");
        mainLogin.add(jButton);

        this.add(mainLogin);
        jButton.addActionListener(new LoginActionListener(login,passwordField, collectionUtilisateur, collectionQuestion, collectionPartie, window) );


    }
}
