import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.util.ArrayList;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException{

        ArrayList<Utilisateur> utilisateurs = new ArrayList<Utilisateur>();

        Theme theme1  = new Theme("Musique");
        Question question1 =new Question(1,10,"Question1",true,true, theme1);
        Question question2 =new Question(1,20,"Question2",true,false, theme1);
        question1.ajouterProposition(new Proposition("Choix1", false));
        question1.ajouterProposition(new Proposition("Choix2", true));
        question1.ajouterProposition(new Proposition("Choix3", false));
        question1.ajouterProposition(new Proposition("Choix4", false));


        question2.ajouterProposition(new Proposition("Choix2", true));
        question2.ajouterProposition(new Proposition("Choix3", true));
        question2.ajouterProposition(new Proposition("Choix4", false));

        Utilisateur utilisateur = new Utilisateur( "Pierre", "pierre","18");
        Administrateur administrateur = new Administrateur("Samuel", "admin","admin");
        MaitreDuJeu maitreDuJeu = new MaitreDuJeu("Maitre", "master", "master");

        CollectionQuestion collectionQuestion= new CollectionQuestion("questions.csv");
        CollectionUtilisateur collectionUtilisateur = new CollectionUtilisateur("users.txt");
        //c.supprimerQuestions();
        collectionQuestion.ajouterQuestion(question1);
        collectionQuestion.ajouterQuestion(question2);

        collectionUtilisateur.ajouterUtilisateur(administrateur);
        collectionUtilisateur.ajouterUtilisateur(utilisateur);
        collectionUtilisateur.ajouterUtilisateur(maitreDuJeu);

        CollectionPartie collectionPartie = new CollectionPartie("parties.csv");

        System.out.println(collectionQuestion.getQuestion(1));
        Window w = new Window(collectionUtilisateur, collectionQuestion, collectionPartie);

        ArrayList<Integer> ali = new ArrayList<>();
        ali.add(0);
        System.out.println("Indice nouvelle question : " + collectionQuestion.getQuestion(1,theme1, ali));
    }
}