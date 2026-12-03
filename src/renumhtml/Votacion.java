package renumhtml;

import java.util.HashMap;
import java.util.LinkedList;

/**
 *
 * @author User
 */
public class Votacion {

    private HashMap<String, Recipiente> casillas = new HashMap<>();
    private LinkedList<Recipiente> recipientes = new LinkedList<>();
    private int maxVotos = 0;
    private String ganador = null;
    private Object tag = null;

    public void votar(String valor, Object tag) {
        Recipiente rec = casillas.get(valor);
        if (rec == null) {
            rec = new Recipiente();
            casillas.put(valor, rec);
            recipientes.add(rec);
        }
        rec.votar(valor, tag);
        maxVotos = 0;
    }

    public String getGanador() {
        if (maxVotos == 0) {
            for (Recipiente r : recipientes) {
                if (r.votos > maxVotos) {
                    maxVotos = r.votos;
                    ganador = r.candidato;
                    tag = r.tag;
                }
            }
        }
        return ganador;
    }
    
    public int getMaxVotos() {
        if (maxVotos == 0) {
            getGanador();
        }
        return maxVotos;
    }
    
    public Object getTag() {
        if (maxVotos == 0) {
            getGanador();
        }
        return tag;
    }

    public class Recipiente {

        public int votos = 0;
        public String candidato = null;
        public Object tag = null;

        public void votar(String candidato, Object tag) {
            if (this.candidato == null) {
                this.candidato = candidato;
                this.tag = tag;
                votos = 1;
            } else if (this.candidato.equals(candidato)) {
                votos++;
            } else {
                System.err.println("Error: voto traspapelado, era para "
                        + candidato + " y lo recibió " + this.candidato);
            }
        }
    }
}
