import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.util.ArrayList;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException{

        ArrayList<Utilisateur> utilisateurs = new ArrayList<Utilisateur>();

        Question question1 =new Question(10,0,"Question1",false,true);
        Question question2 =new Question(10,0,"Question2",false,false);
        question1.ajouterProposition(new Proposition("Choix1", false));
        question1.ajouterProposition(new Proposition("Choix2", true));
        question1.ajouterProposition(new Proposition("Choix3", false));
        question1.ajouterProposition(new Proposition("Choix4", false));

        Utilisateur utilisateur = new Utilisateur( "Pierre", "pierre","18");
        Administrateur administrateur = new Administrateur("Samuel", "admin","admin");
        MaitreDuJeu maitreDuJeu = new MaitreDuJeu("Maitre", "master", "master");

        CollectionQuestion collectionQuestion= new CollectionQuestion("questions.txt");
        CollectionUtilisateur collectionUtilisateur = new CollectionUtilisateur("users.txt");
        //c.supprimerQuestions();
        collectionQuestion.ajouterQuestion(question1);
        collectionQuestion.ajouterQuestion(question2);

        collectionUtilisateur.ajouterUtilisateur(administrateur);
        collectionUtilisateur.ajouterUtilisateur(utilisateur);
        collectionUtilisateur.ajouterUtilisateur(maitreDuJeu);


        System.out.println(collectionQuestion.getQuestion(1));
        Window w = new Window(collectionUtilisateur, collectionQuestion);
        Son s = new Son("applaudissements");
        s.getSon();
    }
}