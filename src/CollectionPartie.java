import java.util.HashMap;


public class CollectionPartie {
    private HashMap<Integer,Partie> parties ;
    private int num =0;
    public CollectionPartie(String fichier){


    }

    public HashMap<Integer,Partie> getParties(){
        return parties;
    }

    public void ajouterPartie(Partie partie){
        parties.put(num, partie);
        num+=1;
    }
}
