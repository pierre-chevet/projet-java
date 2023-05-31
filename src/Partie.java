import java.io.Serializable;
import java.util.ArrayList;

public abstract class Partie implements Serializable {
    protected int difficulte;
    protected int nb_questions;
    private ArrayList<Integer> historique;
    public Partie(int difficulte, int nb_questions){
        this.difficulte = difficulte;
        this.nb_questions =nb_questions;
        historique = new ArrayList<Integer>();
    }
    public int getDifficulte() {
        return difficulte;
    }

    public void setDifficulte(int difficulte) {
        this.difficulte = difficulte;
    }

    public void ajouterQuestionPartie(int indice){
        historique.add(indice);
    }

    public ArrayList<Integer> getQuestionPartie(){
        return historique;
    }

    public int getNb_questions() {
        return nb_questions;
    }

    public void setNb_questions(int nb_questions) {
        this.nb_questions = nb_questions;
    }

    @Override
    public String toString() {
        return "Partie{" +
                "historique=" + historique +
                '}';
    }

    public abstract String[] toCsv();
}
