import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.util.ArrayList;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException{

        ArrayList<Utilisateur> utilisateurs = new ArrayList<Utilisateur>();

        Question question1 =new Question(10,0,"Question1",false, true);
        Question question2 =new Question(10,0,"Question2",false,false);
        CollectionQuestion c= new CollectionQuestion("questions.txt");
        c.supprimer_questions();
        c.ajouter_question(question1);
        c.ajouter_question(question2);
        System.out.println(c.getQuestion(0));
        Window w = new Window();
        /*Son s = new Son("applaudissements");
        s.getSon();*/
        Timer t = new Timer(10);
        t.start();
    }
}