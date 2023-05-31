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

    /*
    * Administration des questions
    * */
    public JPanelAdminQuestion(CollectionQuestion collectionQuestion){
        this.collectionQuestion = collectionQuestion;
        jButtonAjout = new JButton("Ajouter une question");
        JPanel current = this;
        AjoutQuestionActionListener ajoutQuestionActionListener = new AjoutQuestionActionListener(collectionQuestion, this, jButtonAjout);
        jButtonAjout.addActionListener(ajoutQuestionActionListener);


        ajoutQuestionActionListener.showQuestions();
    }


}
