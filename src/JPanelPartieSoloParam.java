import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class JPanelPartieSoloParam extends JPanel {
    public JPanelPartieSoloParam(Utilisateur utilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie){

        setLayout(new GridLayout(2,2));
        JTextField nbQuestion = new JTextField();

        add(nbQuestion);
        
        JButton jButtonSolo =  new JButton("Démarrer");
        add(jButtonSolo);

       /* ArrayList<Theme> themes = new ArrayList<Theme>();
        themes.add(new Theme("Musique"));*/

        ArrayList<Theme> themes = collectionQuestion.getThemes();
        ArrayList<Theme> themesChoisis = new ArrayList<>();
        ArrayList<JCheckBox> themesProposes = new ArrayList<>();
        //String[] strings = new String[themes.size()];
        Iterator<Theme> iter = themes.iterator();
        JCheckBox themePossible;
        int i =0;
        while(iter.hasNext()){
            Theme theme = iter.next();
            themePossible = new JCheckBox(theme.getNom());
            themesProposes.add(themePossible);
            add(themePossible);
        }
        jButtonSolo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAll();

                try{
                    PartieSolo partieSolo = new PartieSolo(1,Integer.parseInt(nbQuestion.getText() ));
                    partieSolo.setThemes(themes);
                    collectionPartie.ajouterPartie(partieSolo);
                    add(new JPanelPartieSolo(utilisateur,collectionQuestion, partieSolo, collectionPartie, themes));
                    Iterator<JCheckBox> iter2 = themesProposes.iterator();
                    Iterator<Theme> iter3 = themes.iterator();
                    JCheckBox caseTheme;
                    Theme themeRecherche;
                    while(iter2.hasNext()){
                        //System.out.println("OK1");
                        caseTheme = iter2.next();
                        System.out.println(caseTheme.getText());
                        System.out.println(caseTheme.isSelected());
                        if(caseTheme.isSelected()) {
                            //System.out.println("OK2");
                            do {
                                //System.out.println("OK3");
                                themeRecherche = iter3.next();
                                System.out.println(themeRecherche.getNom());
                            }
                            while (!themeRecherche.getNom().equals(caseTheme.getText()));
                            themesChoisis.add(themeRecherche);
                            System.out.println("----");
                            System.out.println(themeRecherche.getNom());
                        }
                    }

                } catch(NumberFormatException er){
                    er.printStackTrace();

                }


                repaint();
                revalidate();
            }
        });


    }
}
