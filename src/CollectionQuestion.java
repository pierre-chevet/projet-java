import com.opencsv.*;
import com.opencsv.exceptions.CsvException;

import java.util.ArrayList;
import java.io.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class CollectionQuestion implements Serializable{
    private HashMap<Integer,Question> questions;
    private String fichier;
    private int indice;
    public CollectionQuestion(String fichier){
        this.fichier = fichier;
        indice =0;
        questions = new HashMap<Integer, Question>();
       // importerQuestions();
        CSVReader csvReader = null;
        try {
            csvReader = new CSVReaderBuilder(new FileReader(fichier))
                    .withSkipLines(1)
                    .build();
            List<String[]> allData = csvReader.readAll();
            for (String[] row : allData) {

                questions.put(this.indice, Question.fromCsv(row));
                this.indice+=1;

                for (String cell : row) {
                    System.out.print(cell + ",");
                }
                System.out.println();
            }

        } catch (FileNotFoundException e) {
            System.err.println("Pas encore de fichier");
            //e.printStackTrace();
            //throw new RuntimeException(e);
        } catch (IOException e) {
            System.err.println("Erreur entrée/sortie");
        } catch (CsvException e) {
            System.err.println("Pas un fichier CSV");
        }

    }


    public void ajouterQuestion(Question question){
        questions.put(this.indice,question);

        CSVWriter writer = null;
        try {
            writer = new CSVWriter(new FileWriter(fichier, true));
            String[] record = question.toCsv();
            writer.writeNext(record, false);
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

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

    public int getQuestion(int niveau_difficulte, ArrayList<Theme> themesChoisis,  ArrayList<Integer> ali){

        int longueur = questions.size();
        System.out.println(longueur);
        int nouvIndice;
        do {
            nouvIndice = (int) (Math.random() * longueur);
        }
        while(getQuestion(nouvIndice).getNiveau_difficulte() != niveau_difficulte || !themesChoisis.contains(getQuestion(nouvIndice).getTheme()) || ali.contains(nouvIndice));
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
