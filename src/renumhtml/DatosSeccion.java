package renumhtml;

/**
 *
 * @author User
 */
public class DatosSeccion {
    public static final int TAGS = 0;
    public static final int ENTRECOMILLAS = 1;
    public int posIni, posFin;
    public String cad;
    int tipo;
    public DatosSeccion(int ini, int fin, int tipo, String cad) {
        posIni = ini;
        posFin = fin;
        this.tipo = tipo;
        this.cad = cad;
        //System.out.println(cad);
    }            
}
