public class Clienti extends Thread{

    private final int id;
    private final SportelloBancario sportelloBancario;

    public Clienti(int id, SportelloBancario sportelloBancario) {
        this.id = id;
        this.sportelloBancario = sportelloBancario;
    }

    @Override
    public void run() {

        try {

            System.out.println("cliente " + id + " in attesa...");
            boolean servito = sportelloBancario.accedi(5000);

            if (servito) {

                System.out.println("cliente " + id + ": servito");
                int durata = 2000 + (int)(Math.random() * 2000);
                sleep(durata);
                System.out.println("il cliente: " + id + " è stato dentro per: " + durata/1000 + " secondi");
                sportelloBancario.libera();

            } else {

                System.out.println("cliente " + id + ": rinuncia");

            }

        } catch (InterruptedException e) {

          interrupt();

        }

    }

}
