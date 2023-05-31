import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class JPanelPartieSoloParam extends JPanel {
    /*
    * Ce Panel demande les paramêtres de la partie Solo puis la lance*/
    public JPanelPartieSoloParam(Utilisateur utilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie){

        setLayout(new GridLayout(2,2));

        // demande du nb de Questions
        JTextField nbQuestion = new JTextField();
        add(nbQuestion);


        // sélection d'un thème parmi ceux possibles
        JPanel jp = new JPanel(new FlowLayout());
        ArrayList<Theme> themes = collectionQuestion.getThemes();
        ArrayList<Theme> themesChoisis = new ArrayList<>();
        ArrayList<JCheckBox> themesProposes = new ArrayList<>();
        Iterator<Theme> iter = themes.iterator();
        JCheckBox themePossible;
        int i =0;
        while(iter.hasNext()){
            Theme theme = iter.next();
            themePossible = new JCheckBox(theme.getNom());
            themesProposes.add(themePossible);
            jp.add(themePossible);
        }
        add(jp);


        // Bouton de démarrage
        JButton jButtonSolo =  new JButton("Démarrer");
        add(jButtonSolo);



        // Au clic sur démarrage
        jButtonSolo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                removeAll();

                try{
                    PartieSolo partieSolo = new PartieSolo(1,Integer.parseInt(nbQuestion.getText() ));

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
                    partieSolo.setThemes(themesChoisis);

                } catch(NumberFormatException er){
                    er.printStackTrace();

                }


                repaint();
                revalidate();
            }
        });


    }
}
