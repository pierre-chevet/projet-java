public class Timer extends Thread{
    private int decompte;
    public Timer(int decompte){
        this.decompte = decompte;
    }

    public void setDecompte(int decompte) {
        this.decompte = decompte;
    }

    public int getDecompte() {
        return decompte;
    }

    public void run(){
        while(decompte>0){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            this.setDecompte(decompte-1);
            System.out.println(decompte);
        }

    }
}
