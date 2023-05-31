import com.opencsv.*;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.io.FileReader;

public class CollectionPartie {
    private ArrayList<Partie> parties ;
    private String fichier;
    private int num =0;
    public CollectionPartie(String fichier){
        this.fichier = fichier;
        parties = new ArrayList<Partie>();

        try {
            CSVParser csvParser = new CSVParserBuilder()
        .withSeparator(',')
        .withIgnoreQuotations(true)
        .build();

    CSVReader csvReader = new CSVReaderBuilder(new FileReader(fichier))
        .withSkipLines(1)
        .withCSVParser(csvParser)
        .build();
            String[] nextLine;
            while ((nextLine = csvReader.readNext()) != null) {
                if (nextLine != null) {
                    //Verifying the read data here
                    System.out.println(Arrays.toString(nextLine));
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Pas encore de parties");
        } catch (CsvValidationException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    public ArrayList<Partie> getParties(){
        return parties;
    }

    public void ajouterPartie(Partie partie){

        CSVWriter writer = null;
        try {
            writer = new CSVWriter(new FileWriter(fichier, true));
            String[] record = partie.toCsv();
            writer.writeNext(record, false);

            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        parties.add(partie);
        num+=1;
    }
}
