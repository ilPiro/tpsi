import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        SportelloBancario sportelloBancario = new SportelloBancario();
        List<Clienti> listaClienti = new ArrayList<>();

        for (int i = 0; i < 8; i++) {

            Clienti c = new Clienti(i + 1, sportelloBancario);
            listaClienti.add(c);
            c.start();

        }

        for (Clienti c : listaClienti) {

            c.join();

        }

        System.out.println("RISULTATI FINALI");
        System.out.println("serviti: " + sportelloBancario.getServiti());
        System.out.println("rinunciati: " + sportelloBancario.getRinunciati());

    }
}