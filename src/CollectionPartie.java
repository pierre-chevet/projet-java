import com.opencsv.*;
import com.opencsv.exceptions.CsvValidationException;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class CollectionPartie implements Serializable {
    private HashMap<Integer,Partie> parties ;
    private String fichier;
    private int num =0;

    public CollectionPartie(String fichier){
        this.fichier = fichier;
        parties = new HashMap<Integer,Partie>();
        importerParties();

    }

    public HashMap<Integer,Partie> getParties(){
        return parties;
    }

    public void ajouterPartie(Partie partie){

        parties.put(num,partie);
        num+=1;
        exporterParties();
    }


    /*
    * Import des parties sérialisées depuis le fichier "partie"
    * */
    private void importerParties(){
        File f =   new File(fichier);
        try {
            FileInputStream fos = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fos);
            parties = (HashMap<Integer, Partie>) ois.readObject();// On affecte à partie la HashMap qu'on avait sérialisé
            ois.close();
            fos.close();
        } catch(FileNotFoundException e){
            System.out.println("Premier lancement");

        } catch (IOException|ClassNotFoundException e) {
            System.out.println("Second lancement");
        }
    }

/*
* Export des parties contenues dans la HashMap vers le fichier "partie
* */
    private void exporterParties(){
        File f =   new File(fichier);
        try {
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream ois = new ObjectOutputStream(fos);
            ois.writeObject(parties);
            num+=parties.size();
            ois.close();
            fos.close();
        }catch(FileNotFoundException e){
            System.out.println("Premier lancement");

        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
