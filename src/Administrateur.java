import java.io.Serializable;

public class Administrateur extends Utilisateur implements Serializable {
    public Administrateur(String nom, String login, String password){
        super(nom, login,  password);

    }

}
