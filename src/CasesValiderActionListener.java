import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class CasesValiderActionListener implements ActionListener {
    ArrayList<Proposition> propositions;
    ArrayList<JCheckBox> cases;
    private Timer timer;
    public CasesValiderActionListener(ArrayList<Proposition> propositions, ArrayList<JCheckBox> cases, Timer timer){
        this.propositions = propositions;
        this.cases = cases;
        this.timer = timer;
    }
    public void actionPerformed(ActionEvent e){
        boolean valCorrespond = true;
        Iterator<Proposition> itChoix = propositions.iterator();
        Iterator<JCheckBox> itJCheckBox= cases.iterator();
        Proposition c;
        JCheckBox jcb;
        while(itChoix.hasNext() && itJCheckBox.hasNext()){
            c = itChoix.next();
            jcb = itJCheckBox.next();
            valCorrespond = valCorrespond && (jcb.isSelected() == c.isBonne_reponse());
        }
        timer.interrupt();
        System.out.println(valCorrespond);
    }
}
