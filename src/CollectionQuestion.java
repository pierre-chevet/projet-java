import java.util.ArrayList;
import java.io.*;
import java.util.HashMap;
import java.util.Iterator;

public class CollectionQuestion implements Serializable{
    private HashMap<Integer,Question> questions;
    private String fichier;
    private int indice =0;
    public CollectionQuestion(String fichier){
        this.fichier = fichier;
        importerQuestions();

    }


    public void ajouterQuestion(Question question){
        questions.put(this.indice,question);
        this.indice+=1;
        //exporterQuestions();

    }

    public void supprimerQuestion(Question question){
        questions.remove(question);
        exporterQuestions();

    }

    public void supprimerQuestion(int question){
        questions.remove(question);
        exporterQuestions();

    }

    public void supprimerQuestions(){
        questions = new HashMap<Integer, Question>();
    }

    public Question getQuestion(int index){
        return questions.get(index);
    }


    public HashMap<Integer,Question> getQuestion(){
        return questions;
    }

    public int getQuestion(int niveau_difficulte, Theme theme,  ArrayList<Integer> ali){

        int longueur = questions.size();
        int nouvIndice;
        do {
            nouvIndice = (int) (Math.random() * longueur);
        }
        while(getQuestion(nouvIndice).getNiveau_difficulte() != niveau_difficulte || !getQuestion(nouvIndice).getTheme().equals(theme) || ali.contains(nouvIndice));
        return nouvIndice;
    }



    private void importerQuestions(){
        File f =   new File(fichier);
        questions = new HashMap<Integer, Question>();
        try {
            FileInputStream fos = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fos);
            questions = (HashMap<Integer, Question>) ois.readObject();
            //indice+=questions.size();
            ois.close();
            fos.close();
        } catch(FileNotFoundException e){
            System.out.println("Premier lancement");

        } catch (IOException|ClassNotFoundException e) {
            e.printStackTrace();
        }
    }


    private void exporterQuestions(){
        File f =   new File(fichier);
        try {
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream ois = new ObjectOutputStream(fos);
            ois.writeObject(questions);
            indice+=questions.size();
            ois.close();
            fos.close();
        }catch(FileNotFoundException e){
            System.out.println("Premier lancement");

        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Theme> getThemes(){
        ArrayList<Theme> themes = new ArrayList<Theme>();
        themes.add(new Theme("Musique"));
        themes.add(new Theme("Cinéma"));
        return themes;
    }

}
