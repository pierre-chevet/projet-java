import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginActionListener implements ActionListener {
    private JTextField login;
    private JPasswordField passwordField;
    private CollectionUtilisateur collectionUtilisateur;
    private CollectionQuestion collectionQuestion;
    private CollectionPartie collectionPartie;
    private JFrame window;

    public LoginActionListener(JTextField login, JPasswordField passwordField, CollectionUtilisateur collectionUtilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie,JFrame window){
        this.login = login;
        this.passwordField = passwordField;
        this.collectionUtilisateur = collectionUtilisateur;
        this.collectionQuestion = collectionQuestion;
        this.collectionPartie = collectionPartie;
        this.window = window;

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String loginText = login.getText();
        String passwordText = new String(passwordField.getPassword());
        try{

            Utilisateur utilisateur = collectionUtilisateur.getUtilisateur(loginText);

            System.out.println("PASS1: "+passwordText);
            System.out.println("PASS2: "+utilisateur.getPassword());

            if( utilisateur.getPassword().equals(passwordText)){
                // mdp ok

                window.getContentPane().removeAll();
                if(loginText.equals("admin")){
                    window.getContentPane().add(new JPanelCollectionQuestion(collectionUtilisateur, collectionQuestion));

                } else {

                    JMenuBar jMenuBar = new JMenuBar();
                    JMenu jMenu = new JMenu("Démarrer Partie");
                    JMenuItem jMenuItem1 = new JMenuItem("Solo");
                    JMenuItem jMenuItem2 = new JMenuItem("Equipe");
                    JMenuItem jMenuAide = new JMenuItem("Aide");
                    JButton jHomeButton = new JButton("Accueil");
                    jMenu.add(jMenuItem1);
                    jMenu.add(jMenuItem2);
                    jMenuBar.add(jMenu);
                    jMenuBar.add(jMenuAide);
                    jMenuBar.add(jHomeButton);

                    window.setJMenuBar(jMenuBar);

                    window.getContentPane().add(new JPanelAccueil(utilisateur, collectionQuestion, collectionPartie));
                    jMenuItem1.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            window.getContentPane().removeAll();
                            //window.getContentPane().add(new JPanelPartieSolo(utilisateur, collectionQuestion, new PartieSolo()));

                            window.getContentPane().revalidate();
                            window.getContentPane().repaint();
                        }
                    });
                    jMenuItem2.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            window.getContentPane().removeAll();
                            //window.getContentPane().add(new JPanelPartieEquipe(utilisateur));

                            window.getContentPane().revalidate();
                            window.getContentPane().repaint();
                        }
                    });

                    jHomeButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            window.getContentPane().removeAll();
                            window.getContentPane().add(new JPanelAccueil(utilisateur, collectionQuestion, collectionPartie));

                            window.getContentPane().revalidate();
                            window.getContentPane().repaint();
                        }
                    });




                }

                window.revalidate();
                window.repaint();

            }
            else {
                throw new NullPointerException();
            }
        } catch(NullPointerException err){
            JFrame jf = new JFrame();
            JOptionPane.showMessageDialog(jf,"Mauvaise combinaison login/mdp", "Erreur", JOptionPane.PLAIN_MESSAGE);
        }

    }
}
