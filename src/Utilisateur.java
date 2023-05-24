import java.io.Serializable;
import java.net.PasswordAuthentication;

public class Utilisateur implements Serializable {
    private String nom;
    private int score;
    private String login;
    private String password;

    public  Utilisateur(String nom, String login, String password){
        this.nom = nom;
        this.score =0;
        this.login = login;
        this.password = password;

    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "nom='" + nom + '\'' +
                ", score=" + score +
                ", login='" + login + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
