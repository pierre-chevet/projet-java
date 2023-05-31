import jdk.jshell.execution.Util;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class CollectionUtilisateur implements Serializable {
    private HashMap<String, Utilisateur> utilisateurs;
    String fichier;
    private int indice =0;
    public CollectionUtilisateur(String fichier){
        this.fichier = fichier;
        utilisateurs = new HashMap<String, Utilisateur>();
        importerUtilisateurs();
    }


    public void ajouterUtilisateur(Utilisateur utilisateur){
        utilisateurs.put(utilisateur.getLogin(),utilisateur);
        //exporterUtilisateurs();

    }

    public void supprimerUtilisateur(String login){
        System.out.println("Utilisateur supprimé : "+ login);
        utilisateurs.remove(login);
        //exporterUtilisateurs();

    }

    public void supprimerUtilisateurs(){
        utilisateurs = new HashMap<String,Utilisateur>();
    }



    public Utilisateur getUtilisateur(String login){
        return utilisateurs.get(login);
    }
    public HashMap<String, Utilisateur> getUtilisateurs(){
        return utilisateurs;
    }




    /*
     * Import des utilisateurs sérialisés depuis le fichier "users"
     * */
    private void importerUtilisateurs(){
        File f =   new File(fichier);
        try {
            FileInputStream fos = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fos);
            utilisateurs = (HashMap<String, Utilisateur>)ois.readObject();
            ois.close();
            fos.close();
        } catch(FileNotFoundException e){
            System.out.println("Premier lancement");

        } catch (IOException|ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /*
     * Export des utilisateurs contenus dans la HashMap vers le fichier "users"
     * */
    private void exporterUtilisateurs(){
        File f =   new File(fichier);
        try {
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream ois = new ObjectOutputStream(fos);
            ois.writeObject(utilisateurs);

            //indice+=utilisateurs.size();
            ois.close();
            fos.close();
        }catch(FileNotFoundException e){
            System.out.println("Premier lancement");

        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String toString() {
        return "CollectionUtilisateur{" +
                "utilisateurs=" + utilisateurs +
                ", indice=" + indice +
                '}';
    }
}
