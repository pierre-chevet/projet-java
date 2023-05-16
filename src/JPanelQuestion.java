
import javax.swing.*;
import java.awt.*;

public class JPanelQuestion extends JPanel {
    public JPanelQuestion(){
        Question q = new Question(0,0,"Super Question",false,true);
        super.setBounds(40,50,150,150);
        super.setBackground(new java.awt.Color(200,222,254));
        JLabel label = new JLabel(q.getTitre());
        label.setFont(new Font("Sans_Serif", Font.BOLD, 30));
        super.add(label);
        Choix c1 = new Choix("Ceci est la bonne réponse",false);
        Checkbox checkbox1 = new Checkbox(c1.getTexte());
        super.add(checkbox1);
        Choix c2 = new Choix("Le 1er choix est bien évidemment une réponse fausse",false);
        Checkbox checkbox2 = new Checkbox(c2.getTexte());
        super.add(checkbox2);
    }

    /*
    panel.setBounds(40,50,150,150);
    panel.setBackground(Color.lightGray);*/
}
