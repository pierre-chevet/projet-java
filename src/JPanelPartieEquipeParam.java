import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class JPanelPartieEquipeParam extends JPanel{
    /*
    * Ce Panel demande les paramêtres de la partie Solo puis la lance */
    public JPanelPartieEquipeParam(Utilisateur utilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie) {

        super.setBackground(Color.lightGray);

        setLayout(new GridLayout(4,2));



        // Sélection difficulte
        add(new JLabel("Difficulte :"));
        String difficultesPossibles[] = {"Facile","Moyen","Difficile","Expert"};
        JComboBox difficultes= new JComboBox(difficultesPossibles);
        add(difficultes);


        // Sélection nbQuestion
        JTextField nbQuestion = new JTextField();
        add(new JLabel("Nb questions :"));
        add(nbQuestion);



        // Sélection TypePartie
        ButtonGroup typePartie = new ButtonGroup();

        JRadioButton type1 = new JRadioButton("Type 1");
        type1.setActionCommand("type1");
        JRadioButton type2 = new JRadioButton("Type 2");
        type2.setActionCommand("type2");
        typePartie.add(type1);
        typePartie.add(type2);
        JPanel jp = new JPanel(new FlowLayout());
        jp.add(type1);
        jp.add(type2);
        add(jp);

        // Sélection Themes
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
            add(themePossible);
        }



        // Bouton démarrage
        JButton jButtonSolo =  new JButton("Démarrer Equipe");
        add(jButtonSolo);




        jButtonSolo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try{
                    int nbQ =  Integer.parseInt(nbQuestion.getText());

                    int dif = difficultes.getSelectedIndex();

                    System.out.println("Difficulté : " + dif);
                    removeAll();
                    boolean trouve = false;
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

                    if(typePartie.getSelection().getActionCommand().equals("type1")){
                        System.out.println("Type1");

                    PartieEquipe partieEquipe = new PartieEquipe(dif,nbQ, VersionPartie.VERSION1);
                    partieEquipe.setThemes(themesChoisis);
                        add(new JPanelPartieEquipe(utilisateur,collectionQuestion, partieEquipe, collectionPartie, themesChoisis));
                        collectionPartie.ajouterPartie(partieEquipe);
                    } else {

                        System.out.println("Type2");
                        PartieEquipe partieEquipe = new PartieEquipe(dif, nbQ, VersionPartie.VERSION2);
                        partieEquipe.setThemes(themesChoisis);
                        add(new JPanelPartieEquipe(utilisateur, collectionQuestion, partieEquipe, collectionPartie,themesChoisis));
                        collectionPartie.ajouterPartie(partieEquipe);
                    }



                } catch(NumberFormatException er){
                    er.printStackTrace();

                }


                repaint();
                revalidate();
            }
        });



/*
        PartieEquipe partieEquipe = new PartieEquipe(1,2, VersionPartie.VERSION1);
        add(new JPanelPartieEquipe(utilisateur,collectionQuestion, partieEquipe));
        */


    }

}
