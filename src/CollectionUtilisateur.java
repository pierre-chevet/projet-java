import jdk.jshell.execution.Util;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class CollectionUtilisateur implements Serializable {
    private HashMap<Integer, Utilisateur> utilisateurs;
    String fichier;
    private int indice =0;
    public CollectionUtilisateur(String fichier){
        this.fichier = fichier;
        importerUtilisateurs();
    }


    public void ajouterUtilisateur(Utilisateur utilisateur){
        utilisateurs.put(indice,utilisateur);
        indice+=1;
        exporterUtilisateurs();

    }

    public void supprimerUtilisateur(Utilisateur utilisateur){
        utilisateurs.remove(utilisateur);
        exporterUtilisateurs();

    }

    public void supprimerUtilisateurs(){
        utilisateurs = new HashMap<Integer,Utilisateur>();
    }

    public Utilisateur getUtilisateur(int index){
        return utilisateurs.get(index);
    }



    private void importerUtilisateurs(){
        File f =   new File(fichier);
        utilisateurs = new HashMap<Integer, Utilisateur>();
        try {
            FileInputStream fos = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fos);
            utilisateurs = (HashMap<Integer, Utilisateur>)ois.readObject();
            ois.close();
            fos.close();
        } catch(FileNotFoundException e){
            System.out.println("Premier lancement");

        } catch (IOException|ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void exporterUtilisateurs(){
        File f =   new File(fichier);
        try {
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream ois = new ObjectOutputStream(fos);
            ois.writeObject(utilisateurs);

            indice+=utilisateurs.size();
            ois.close();
            fos.close();
        }catch(FileNotFoundException e){
            System.out.println("Premier lancement");

        } catch(IOException e) {
            e.printStackTrace();
        }
    }



}
