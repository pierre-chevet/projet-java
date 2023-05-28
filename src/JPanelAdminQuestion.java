import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class JPanelAdminQuestion extends JPanel{
    private CollectionQuestion collectionQuestion;
    private JButton jButtonAjout;

    public JPanelAdminQuestion(CollectionQuestion collectionQuestion){
        this.collectionQuestion = collectionQuestion;
        jButtonAjout = new JButton("Ajouter une question");
        JPanel current = this;

        jButtonAjout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame jFrame = new JFrame("Ajouter un utilisateur");
                jFrame.getContentPane().setLayout(new GridLayout(6,2));

                ButtonGroup difficultes = new ButtonGroup();

                JRadioButton facile = new JRadioButton("Facile");
                facile.setActionCommand("1");
                difficultes.add(facile);

                JRadioButton intermediaire = new JRadioButton("Intermédiaire");
                intermediaire.setActionCommand("2");
                difficultes.add(intermediaire);

                JRadioButton difficile = new JRadioButton("Difficile");
                difficile.setActionCommand("3");
                difficultes.add(difficile);

                JRadioButton expert = new JRadioButton("Expert");
                expert.setActionCommand("4");
                difficultes.add(expert);

                JPanel jPanelDifficulte = new JPanel();
                jPanelDifficulte.setLayout(new GridLayout(1,4));
                jPanelDifficulte.add(facile);
                jPanelDifficulte.add(intermediaire);
                jPanelDifficulte.add(difficile);
                jPanelDifficulte.add(expert);


                JTextField titre = new JTextField();
                JTextField score = new JTextField();
                JCheckBox malus = new JCheckBox("Malus");
                JCheckBox unique = new JCheckBox("Réponse unique");



                jFrame.getContentPane().add(new JLabel("Titre : "));
                jFrame.getContentPane().add(titre);
                jFrame.getContentPane().add(new JLabel("Difficulte : "));
                jFrame.getContentPane().add(jPanelDifficulte);
                jFrame.getContentPane().add(new JLabel("Score : "));
                jFrame.getContentPane().add(score);
                jFrame.getContentPane().add(malus);
                jFrame.getContentPane().add(unique);

                int nbProp =1;
                JPanel jPanelPropositions = new JPanel(new GridLayout(1,2));
                ArrayList<JTextField> jTextFieldArrayList = new ArrayList<JTextField>();
                ArrayList<JCheckBox> jCheckBoxArrayList = new ArrayList<JCheckBox>();


                JTextField propt = new JTextField();
                JCheckBox checkBox = new JCheckBox();
                jPanelPropositions.add(new JLabel("Proposition : "));
                jPanelPropositions.add(propt);
                jPanelPropositions.add(checkBox);
                jTextFieldArrayList.add(propt);
                jCheckBoxArrayList.add(checkBox);


                jFrame.getContentPane().add(jPanelPropositions);


                JButton ajouterProposition = new JButton("Ajouter Proposition");
                jFrame.getContentPane().add(ajouterProposition);

                ajouterProposition.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        JTextField propt = new JTextField();
                        JCheckBox checkBox = new JCheckBox();
                        jPanelPropositions.add(new JLabel("Proposition : "));
                        jPanelPropositions.add(propt);
                        jPanelPropositions.add(checkBox);
                        jTextFieldArrayList.add(propt);
                        jCheckBoxArrayList.add(checkBox);
                        //nbProp+=1;
                        jPanelPropositions.setLayout(new GridLayout(nbProp,2));
                        jPanelPropositions.repaint();
                        jPanelPropositions.revalidate();
                    }
                });

                JButton saveButton = new JButton("Enregistrer");
                jFrame.getContentPane().add(saveButton);

                saveButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {



                        try{

                        Question question = new Question(Integer.parseInt(difficultes.getSelection().getActionCommand()),Integer.parseInt(score.getText()),titre.getText(),malus.isSelected(), unique.isSelected());
                        Iterator<JTextField> it = jTextFieldArrayList.iterator();
                        Iterator<JCheckBox> itcheck = jCheckBoxArrayList.iterator();
                        while(it.hasNext() && itcheck.hasNext() ){
                            question.ajouterProposition(new Proposition(it.next().getText(), itcheck.next().isSelected()));
                        }

                        collectionQuestion.ajouterQuestion(question);


                        System.out.println(collectionQuestion);
                        showQuestions();
                        jFrame.dispose();
                        } catch(NumberFormatException exception){
                            JFrame jf = new JFrame("Erreur");
                            JOptionPane.showMessageDialog(jf,"Le score doit être un nombre !");

                        }
                    }
                });


                jFrame.setSize(400,500);
                jFrame.setVisible(true);
                jFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);



            }
        });


        showQuestions();
    }


    public void showQuestions(){

        JPanel current = this;
        HashMap<Integer, Question> questionHashMap = collectionQuestion.getQuestion();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        removeAll();
        add(jButtonAjout);
        for(Integer clef : questionHashMap.keySet()){
            System.out.println(clef+" "+questionHashMap.get(clef) );

            JPanel jPanel = new JPanel(new GridLayout(1,2));
            jPanel.add(new JLabel(questionHashMap.get(clef).getTitre()  ));
            JButton jButton = new JButton("Supprimer");
            jPanel.add(jButton);
            add(jPanel);

            jButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.out.println(e.getSource() );
                    collectionQuestion.supprimerQuestion(clef);
                    current.remove(jPanel);

                    System.out.println(collectionQuestion);
                    current.revalidate();
                    current.repaint();
                }
            });



        }
    }
}
