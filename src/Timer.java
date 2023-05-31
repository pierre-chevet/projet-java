import javax.swing.*;

public class Timer extends Thread{
    private int decompte;
    private TimerActionListener timerActionListener;
    private JPanelAccueil jPanelAccueil;

    /*
    * Le Timer se veut être simple pour pouvoir être utilisé dans d'autres contexte si besoin
    * Un ActionListener et un décompte lui est fourni */
    public Timer(int decompte, TimerActionListener timerActionListener){
        this.decompte = decompte;
        this.timerActionListener = timerActionListener;
        this.jPanelAccueil = jPanelAccueil;

    }

    public TimerActionListener getTimerActionListener() {
        return timerActionListener;
    }

    public void setDecompte(int decompte) {
        this.decompte = decompte;
    }

    public int getDecompte() {
        return decompte;
    }

    public void run(){
        try {
            while (decompte > 0) {
                Thread.sleep(1000);
                this.setDecompte(decompte - 1);
                System.out.println(decompte);
            }
            timerActionListener.actionPerformed();
        }
        catch(InterruptedException e) {
            e.getMessage(); //Questionnaire validé par l'utilisateur, interruption prévue, ne pas remonter l'exception.
        }
        }

    }
