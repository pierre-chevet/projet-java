import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JPanelCollectionQuestion extends JPanel {
        public JPanelCollectionQuestion(CollectionUtilisateur collectionUtilisateur, CollectionQuestion collectionQuestion){
            setBounds(40,50,150,150);
            setBackground(Color.blue);


            JPanel jPanel = new JPanel(new GridLayout(3,1));

            JButton jButtonUsers = new JButton("Utilisateurs");
            JButton jButtonQuestions = new JButton("Questions");

            JPanelAdminUsers jPanelAdminUsers = new JPanelAdminUsers(collectionUtilisateur);
            JPanelAdminQuestion jPanelAdminQuestion = new JPanelAdminQuestion(collectionQuestion);

            add(jButtonUsers);
            add(jButtonQuestions);

            jPanel.add(jPanelAdminUsers);

            add(jPanel);



            jButtonUsers.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    jPanel.removeAll();
                    jPanel.add(jPanelAdminUsers);
                    jPanel.revalidate();
                    jPanel.repaint();
                }
            });


            jButtonQuestions.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    jPanel.removeAll();
                    jPanel.add(jPanelAdminQuestion);
                    jPanel.revalidate();
                    jPanel.repaint();
                }
            });










        }

}
