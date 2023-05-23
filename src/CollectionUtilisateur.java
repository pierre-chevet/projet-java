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
        importerUtilisateurs();
    }


    public void ajouterUtilisateur(Utilisateur utilisateur){
        utilisateurs.put(utilisateur.getLogin(),utilisateur);
        exporterUtilisateurs();

    }

    public void supprimerUtilisateur(Utilisateur utilisateur){
        utilisateurs.remove(utilisateur);
        exporterUtilisateurs();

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




    private void importerUtilisateurs(){
        File f =   new File(fichier);
        utilisateurs = new HashMap<String, Utilisateur>();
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



}
