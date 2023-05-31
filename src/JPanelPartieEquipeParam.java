import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class JPanelPartieEquipeParam extends JPanel{
    public JPanelPartieEquipeParam(Utilisateur utilisateur, CollectionQuestion collectionQuestion, CollectionPartie collectionPartie) {

        //super.setBounds(40,50,150,150);
        super.setBackground(Color.lightGray);

        setLayout(new GridLayout(4,2));
        JTextField difficulte = new JTextField();

        add(new JLabel("Difficulte :"));
        add(difficulte);
        JTextField nbQuestion = new JTextField();
        add(new JLabel("Nb questions :"));
        add(nbQuestion);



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

        ArrayList<Theme> themes =    collectionQuestion.getThemes();
        String[] strings = new String[themes.size()];
        Iterator<Theme> iter = themes.iterator();
        int i =0;
        while(iter.hasNext()){
            Theme theme = iter.next();
            strings[i]  = theme.getNom();
            i++;
        }
        JComboBox jComboBox = new JComboBox(strings);
        add(jComboBox);

        JButton jButtonSolo =  new JButton("Démarrer Equipe");
        add(jButtonSolo);


        jButtonSolo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try{
                    int nbQ =  Integer.parseInt(nbQuestion.getText());
                    int dif = Integer.parseInt(difficulte.getText());
                    removeAll();

                    if(typePartie.getSelection().getActionCommand().equals("type1")){
                        System.out.println("Type1");

                    PartieEquipe partieEquipe = new PartieEquipe(dif,nbQ, VersionPartie.VERSION1);
                        add(new JPanelPartieEquipe(utilisateur,collectionQuestion, partieEquipe));
                        collectionPartie.ajouterPartie(partieEquipe);
                    } else {

                        System.out.println("Type2");
                        PartieEquipe partieEquipe = new PartieEquipe(dif,nbQ, VersionPartie.VERSION2);
                    add(new JPanelPartieEquipe(utilisateur,collectionQuestion, partieEquipe));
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
