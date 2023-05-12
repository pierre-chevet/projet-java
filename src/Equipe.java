import java.util.ArrayList;

public class Equipe {
    private String nom;
    private ArrayList<Utilisateur> utilisateurs;
    public Equipe(String nom){
        this.utilisateurs = new ArrayList<Utilisateur>();
        this.nom = nom;
    }
    public void ajouter_utilisateur(Utilisateur utilisateur){
        utilisateurs.add(utilisateur);
    }
    public void supprimer_utilisateur(Utilisateur utilisateur){
        utilisateurs.remove(utilisateur);
    }
}
