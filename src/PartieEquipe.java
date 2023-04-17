public class PartieEquipe extends Partie{
    private int scoreA;
    private int scoreB;
    private VersionPartie versionPartie;
    public PartieEquipe(int difficulte, int nb_question, VersionPartie versionPartie){
        super(difficulte, nb_question);
        this.versionPartie = versionPartie;
        scoreA =0;
        scoreB =0;
    }
}
