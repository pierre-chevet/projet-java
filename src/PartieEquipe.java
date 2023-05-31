public class PartieEquipe extends Partie{
    private int scoreA;
    private int scoreB;
    private VersionPartie versionPartie;
    private char equipeActuelle = 'A';// equipe A =false equipe B = true

    public PartieEquipe(int difficulte, int nb_question, VersionPartie versionPartie){
        super(difficulte, nb_question);
        this.versionPartie = versionPartie;
        scoreA =0;
        scoreB =0;
    }

    public void setScoreA(int scoreA) {
        this.scoreA = scoreA;
    }
    public int getScoreA() {
        return scoreA;
    }

    public void setScoreB(int scoreB) {
        this.scoreB = scoreB;
    }
    public int getScoreB() {
        return scoreB;
    }

    public char getEquipeActuelle(){
        return equipeActuelle;
    }

    public void setEquipeActuelle(char equipeActuelle) {
        this.equipeActuelle = equipeActuelle;
    }

    public VersionPartie getVersionPartie() {
        return versionPartie;
    }

    /*
    * Change l'équipe actuelle
    * */
    public void changeEquipe(){
        if(equipeActuelle == 'A'){
            equipeActuelle = 'B';
        }
        else{
            equipeActuelle = 'A';
        }
    }

    /*
     * Export CSV envisagé pour les parties */
    public String[] toCsv(){

        return new String[] {String.valueOf(super.getDifficulte()), String.valueOf(super.getNb_questions()), String.valueOf(scoreA), String.valueOf(scoreB) };
    }
}
