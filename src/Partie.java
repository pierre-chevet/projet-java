import java.io.Serializable;

public class Partie implements Serializable {
    protected int difficulte;
    protected int nb_questions;
    public Partie(int difficulte, int nb_questions){
        this.difficulte = difficulte;
        this.nb_questions =nb_questions;
    }
    public int getDifficulte() {
        return difficulte;
    }

    public void setDifficulte(int difficulte) {
        this.difficulte = difficulte;
    }

    public int getNb_questions() {
        return nb_questions;
    }

    public void setNb_questions(int nb_questions) {
        this.nb_questions = nb_questions;
    }

}
