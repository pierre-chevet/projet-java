import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Window extends JFrame {
    public Window(CollectionUtilisateur collectionUtilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie){
        super("SuperQuizz");
        setSize(400,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setLayout(new BorderLayout());


        Utilisateur[] utilisateurActif =new Utilisateur[1];
        JPanelLogin jPanelLogin = new JPanelLogin(this,utilisateurActif, collectionUtilisateur, collectionQuestion, collectionPartie);

        super.getContentPane().add(jPanelLogin);
        /*
        JMenuBar jMenuBar = new JMenuBar();
        JMenu jMenu = new JMenu("Démarrer Partie");
        JMenuItem jMenuItem1 = new JMenuItem("Solo");
        JMenuItem jMenuItem2 = new JMenuItem("Equipe");
        JMenuItem jMenuAide = new JMenuItem("Aide");
        JButton jAdminButton = new JButton("Admin");
        jMenu.add(jMenuItem1);
        jMenu.add(jMenuItem2);
        jMenuBar.add(jMenu);
        jMenuBar.add(jMenuAide);
        jMenuBar.add(jAdminButton);

        super.setJMenuBar(jMenuBar);

        JPanelQuestion jPanelQuestion = new JPanelQuestion();
        getContentPane().add(jPanelQuestion);
        JPanelAdmin jPanelAdmin = new JPanelAdmin();


        jAdminButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Window.super.getContentPane().remove(jPanelQuestion);
                Window.super.add(jPanelAdmin);
            }
        });*/

        setBounds(10,10,500,500);
    }


}
