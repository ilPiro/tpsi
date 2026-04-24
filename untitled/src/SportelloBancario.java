public class SportelloBancario {

    private int cassieriLiberi = 2;
    private int serviti = 0;
    private int rinunciati = 0;

    public synchronized boolean accedi(int timeout) throws InterruptedException {

        int scadenza = (int) System.currentTimeMillis() + timeout;

        while (cassieriLiberi == 0) {

            int rimanente = scadenza - (int) System.currentTimeMillis();

            if (rimanente <= 0) {

                rinunciati++;

                return false;

            }

            wait(rimanente);

        }

        cassieriLiberi--;
        serviti++;

        return true;

    }

    public synchronized void libera(){

        cassieriLiberi++;
        notifyAll();

    }

    public int getServiti() {
        return serviti;
    }

    public int getRinunciati() {
        return rinunciati;
    }
}
