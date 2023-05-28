import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class BoutonRadioValiderActionListener implements ActionListener {
    ArrayList<Proposition> propositions;
    ArrayList<JRadioButton> boutonsRadio;
    private Timer timer;
    public BoutonRadioValiderActionListener(ArrayList<Proposition> propositions, ArrayList<JRadioButton> boutonsRadio, Timer timer){
        this.propositions = propositions;
        this.boutonsRadio = boutonsRadio;
        this.timer =timer;
    }
    public void actionPerformed(ActionEvent e){
        boolean valCorrespond = true;
        Iterator<Proposition> itChoix = propositions.iterator();
        Iterator<JRadioButton> itJRadioButton = boutonsRadio.iterator();
        Proposition c;
        JRadioButton jrb;
        while(itChoix.hasNext() && itJRadioButton.hasNext()){
            c = itChoix.next();
            jrb = itJRadioButton.next();
            valCorrespond = valCorrespond && (jrb.isSelected() == c.isBonne_reponse());
        }
        timer.interrupt();
        System.out.println(valCorrespond);

    }
}

