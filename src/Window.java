import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Window extends JFrame {
    /*
    * Fenetre principale du programme
    * Elle prend en entrée les trois collections fondatrices du projet : utilisateurs, parties, questions
    * */
    public Window(CollectionUtilisateur collectionUtilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie){
        super("SuperQuizz");
        setSize(400,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setLayout(new BorderLayout());


        Utilisateur[] utilisateurActif =new Utilisateur[1];
        JPanelLogin jPanelLogin = new JPanelLogin(this,utilisateurActif, collectionUtilisateur, collectionQuestion, collectionPartie);

        super.getContentPane().add(jPanelLogin);

        setBounds(10,10,500,500);
    }


}
