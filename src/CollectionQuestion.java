import java.util.ArrayList;
import java.io.*;

public class CollectionQuestion implements Serializable{
    private ArrayList<Question> questions;
    String fichier;
    public CollectionQuestion(String fichier){
        this.fichier = fichier;
        importer_questions();

    }


    public void ajouter_question(Question question){
        questions.add(question);
        exporter_questions();

    }

    public void supprimer_question(Question question){
        questions.remove(question);
        exporter_questions();

    }

    public void supprimer_questions(){
        questions = new ArrayList<Question>();
    }

    public Question getQuestion(int index){
        return questions.get(index);
    }

    private void importer_questions(){
        File f =   new File(fichier);
        questions = new ArrayList<Question>();
        try {
            FileInputStream fos = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fos);
            questions = (ArrayList<Question>)ois.readObject();
            ois.close();
            fos.close();
        } catch(FileNotFoundException e){
            System.out.println("Premier lancement");

        } catch (IOException|ClassNotFoundException e) {
            e.printStackTrace();
        }
    }


    private void exporter_questions(){
        File f =   new File(fichier);
        try {
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream ois = new ObjectOutputStream(fos);
            ois.writeObject(questions);
            ois.close();
            fos.close();
        }catch(FileNotFoundException e){
            System.out.println("Premier lancement");

        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
