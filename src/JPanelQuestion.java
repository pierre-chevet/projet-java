
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;

public class JPanelQuestion extends JPanel {
    private Partie partie;
    private CollectionQuestion collectionQuestion;
    public JPanelQuestion(Partie partie, CollectionQuestion collectionQuestion){
        this.partie = partie;
        this.collectionQuestion = collectionQuestion;
        super.setBounds(100, 100, 300, 200);
        super.setLayout(new GridBagLayout());

        /*Question q = new Question(0,0,"Super Question",false,true);
        super.setBounds(40,50,150,150);
        super.setBackground(new java.awt.Color(200,222,254));
        JLabel label = new JLabel(q.getTitre());
        label.setFont(new Font("Sans_Serif", Font.BOLD, 30));
        super.add(label);
        Choix c1 = new Choix("Ceci est la bonne réponse",false);
        Checkbox checkbox1 = new Checkbox(c1.getTexte());
        super.add(checkbox1);
        Choix c2 = new Choix("Le 1er choix est bien évidemment une réponse fausse",false);
        Checkbox checkbox2 = new Checkbox(c2.getTexte());
        super.add(checkbox2);*/
    }
    public void afficheQuestion(int indice, Timer timer){
        this.removeAll();

        try{
            Question q = collectionQuestion.getQuestion(indice);

            System.out.println(q);
            JPanel jpTitre =new JPanel(new FlowLayout());
            jpTitre.add(new JLabel(q.getTitre()));
            this.add(jpTitre);
            ArrayList<Proposition> alc = q.getPropositions();

            System.out.println(alc);
            Iterator<Proposition> iter = alc.iterator();
            Proposition ch;
            this.setLayout(new GridLayout(2,1));
            JPanel jPanel = new JPanel(new GridLayout(2,2));
            System.out.println(q.isUnique());


            if(q.isUnique()) {
                ArrayList<JRadioButton> aljrb = new ArrayList<>();
                ButtonGroup groupe = new ButtonGroup();
                JRadioButton jrb;
                while (iter.hasNext()) {
                    ch = iter.next();
                    System.out.println(ch);
                    jrb = new JRadioButton(ch.getTexte());
                    aljrb.add(jrb);
                    groupe.add(jrb);
                    jPanel.add(jrb);
                }
                this.add(jPanel);
                JButton valider = new JButton("Valider");
                this.add(valider);
                BoutonRadioValiderActionListener instance = new BoutonRadioValiderActionListener(partie, q,aljrb, timer,this, collectionQuestion);
                valider.addActionListener(instance);
            }
            else {
                ArrayList<JCheckBox> aljcb = new ArrayList<>();
                JCheckBox jcb;
                while (iter.hasNext()) {
                    ch = iter.next();
                    System.out.println(ch);
                    jcb = new JCheckBox(ch.getTexte());
                    aljcb.add(jcb);
                    jPanel.add(jcb);
                }
                this.add(jPanel);
                JButton valider = new JButton("Valider");
                this.add(valider);
                CasesValiderActionListener instance = new CasesValiderActionListener(partie,q,aljcb, timer, this, collectionQuestion);
                valider.addActionListener(instance);
            }








        }
        catch(Exception e){
            System.out.println("Impossible de récupérer la question à l'indice " + indice);
        }

        this.repaint();
        this.revalidate();

        /*
        c1.gridwidth = 1;
        c1.gridx = 0;
        c1.gridy = 0;
        int flag = 0;
        while(iter.hasNext()){
            if(flag ==1) {
                c1.gridy = c1.gridy+1;
                c1.gridx = c1.gridx - 4;
                flag = 0;
            }
            else{
                flag = flag + 1;
                c1.gridx = c1.gridx + 4;
            }
            ch = iter.next();
            System.out.println(ch);
            super.add(new JLabel(ch.getTexte()),c1);
        }*/

        /*JLabel proposition1 = new JLabel(alc.get(0).getTexte());
        JLabel proposition2 = new JLabel(alc.get(1).getTexte());
        JLabel proposition3 = new JLabel(alc.get(2).getTexte());
        JLabel proposition4 = new JLabel(alc.get(3).getTexte());
        super.add(proposition1);
        super.add(proposition2);
        super.add(proposition3);
        super.add(proposition4);*/
    }





    /*
    panel.setBounds(40,50,150,150);
    panel.setBackground(Color.lightGray);*/
}
