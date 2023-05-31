public class PartieSolo extends Partie{
    private int score;
    public PartieSolo(int difficulte, int nb_questions){
        super(difficulte, nb_questions);
        this.score =0;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    /*
    * Export CSV envisagé pour les parties */
    public String[] toCsv(){
        return new String[] {String.valueOf(super.getDifficulte()), String.valueOf(super.getNb_questions()), String.valueOf(score)};
    }
}
