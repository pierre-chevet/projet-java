import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class JPanelAdmin extends JPanel {
        public JPanelAdmin(CollectionUtilisateur collectionUtilisateur){
            super.setBounds(40,50,150,150);
            super.setBackground(Color.blue);
            HashMap<String, Utilisateur> utilisateurHashMap = collectionUtilisateur.getUtilisateurs();

            JPanel jPanel = new JPanel(new GridLayout(3,1));
            for(String clef : utilisateurHashMap.keySet()){
                System.out.println(clef+" "+utilisateurHashMap.get(clef));
                jPanel.add(new JLabel(clef));
            }
            super.add(jPanel);

        }

}
