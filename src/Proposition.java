import com.google.gson.Gson;

import java.io.Serializable;

public class Proposition implements Serializable {
    private String texte;
    private boolean bonne_reponse;
    Proposition(String texte, boolean bonne_reponse){
        this.texte=texte;
        this.bonne_reponse = bonne_reponse;
    }

    @Override
    public String toString() {
        return "{texte:" +
                "'" + texte + '\'' +
                ",bonne_reponse:" + bonne_reponse +
                "}";
    }

    public String getTexte() {
        return texte;
    }

    public void setTexte(String texte) {
        this.texte = texte;
    }

    public boolean isBonne_reponse() {
        return bonne_reponse;
    }

    public void setBonne_reponse(boolean bonne_reponse) {
        this.bonne_reponse = bonne_reponse;
    }



}
