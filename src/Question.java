import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class Question implements Serializable {
    private int niveau_difficulte;
    private int score;
    private Theme theme;
    private String titre;
    private boolean malus;
    private ArrayList<Proposition> propositions;
    private boolean unique;
    //public void ajouter_question(){};

    Question(int niveau_difficulte, int score, String titre, boolean malus,boolean unique, Theme theme){
        this.niveau_difficulte = niveau_difficulte;
        this.score = score;
        this.titre = titre;
        this.malus = malus;
        this.unique = unique;
        this.propositions = new ArrayList<Proposition>();
        this.theme = theme;
    }

    public int getNiveau_difficulte() {
        return niveau_difficulte;
    }

    public void setNiveau_difficulte(int niveau_difficulte) {
        this.niveau_difficulte = niveau_difficulte;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public boolean isMalus() {
        return malus;
    }

    public void setMalus(boolean malus) {
        this.malus = malus;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }
    public void ajouterProposition(Proposition c){
        this.propositions.add(c);
    }

    public ArrayList<Proposition> getPropositions() {
        return propositions;
    }

    public Iterator<Proposition> iterator() {
        return propositions.iterator();
    }

    public boolean isUnique() {
        return unique;
    }

    public Theme getTheme() {
        return theme;
    }

    public void setTheme(Theme theme) {
        this.theme = theme;
    }

    @Override
    public String toString() {
        return "Question{" +
                "niveau_difficulte=" + niveau_difficulte +
                ", score=" + score +
                ", titre='" + titre + '\'' +
                ", malus=" + malus +
                '}';
    }
}
