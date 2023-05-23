import javax.lang.model.type.NullType;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Window extends JFrame {
    public Window(CollectionUtilisateur collectionUtilisateur, CollectionQuestion collectionQuestion){
        super("SuperQuizz");
        setSize(400,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setLayout(new BorderLayout());


        Utilisateur[] utilisateurActif =new Utilisateur[1];
        JPanelLogin jPanelLogin = new JPanelLogin(this,utilisateurActif, collectionUtilisateur);

        super.getContentPane().add(jPanelLogin);
/*
        JPanelQuestion jPanelQuestion = new JPanelQuestion();
        getContentPane().add(jPanelQuestion);*/

        //JPanelAdmin jPanelAdmin = new JPanelAdmin();



        setBounds(10,10,500,500);
    }


}
