import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class AjoutQuestionActionListener implements ActionListener {
    private CollectionQuestion collectionQuestion;
    private JPanel currentPanel;
    private JButton jButtonAjout;

    /*
    * Création d'un ActionListener lors de l'ajout d'une question dans la base*/
    public AjoutQuestionActionListener(CollectionQuestion collectionQuestion, JPanel currentPanel, JButton jButtonAjout){
        this.collectionQuestion = collectionQuestion;
        this.currentPanel = currentPanel;
        this.jButtonAjout = jButtonAjout;
    }

    /*
    * Action lors de l'ajout dans la base
    * */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Nouvelle fenetre
        JFrame jFrame = new JFrame("Ajouter un utilisateur");
        jFrame.getContentPane().setLayout(new GridLayout(7,2));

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
        JTextField themec = new JTextField();
        JTextField score = new JTextField();
        JCheckBox malus = new JCheckBox("Malus");
        JCheckBox unique = new JCheckBox("Réponse unique");



        jFrame.getContentPane().add(new JLabel("Titre : "));
        jFrame.getContentPane().add(titre);
        jFrame.getContentPane().add(new JLabel("Theme : "));
        jFrame.getContentPane().add(themec);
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
                    Theme theme = new Theme(themec.getText());
                    Question question = new Question(Integer.parseInt(difficultes.getSelection().getActionCommand()),Integer.parseInt(score.getText()),titre.getText(),malus.isSelected(), unique.isSelected(), theme);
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

    public void showQuestions(){

        JPanel current = currentPanel;
        HashMap<Integer, Question> questionHashMap = collectionQuestion.getQuestion();
        currentPanel.setLayout(new BoxLayout(current, BoxLayout.Y_AXIS));
        currentPanel.removeAll();
        currentPanel.add(jButtonAjout);
        for(Integer clef : questionHashMap.keySet()){
            System.out.println(clef+" "+questionHashMap.get(clef) );

            JPanel jPanel = new JPanel(new GridLayout(1,2));
            jPanel.add(new JLabel(questionHashMap.get(clef).getTitre()  ));
            JButton jButton = new JButton("Supprimer");
            jPanel.add(jButton);
            currentPanel.add(jPanel);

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
