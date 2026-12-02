package renumhtml;

import java.util.LinkedList;

/**
 *
 * @author User
 */
public class ExtraerSecciones {

    private int posFuente = 0;
    private String sFuente = null;
    private LinkedList<DatosSeccion> secciones = null;

    public ExtraerSecciones(String cad) {
        sFuente = cad;
        posFuente = 0;
        encuentraSecciones();
    }

    public void encuentraSecciones() {
        secciones = new LinkedList<>();
        int pos = 0;
        int max = sFuente.length();
        while (pos < max) {
            int posIni = sFuente.indexOf('"', pos);
            if (posIni < 0) {
                if (max > pos + 1) {
                    secciones.addLast(new DatosSeccion(pos, max, DatosSeccion.TAGS, sFuente.substring(pos)));
                }
                break;
            }
            int posFin = sFuente.indexOf('"', posIni + 1);
            if (posFin < 0) { //comillas que no se cierran, por ahora se ignora
                break;
            }
            if (posIni > pos) {
                secciones.addLast(new DatosSeccion(pos, posIni, DatosSeccion.TAGS, sFuente.substring(pos, posIni)));
            }
            if (posFin > posIni + 1) {
                secciones.addLast(new DatosSeccion(posIni + 1, posFin, DatosSeccion.ENTRECOMILLAS, sFuente.substring(posIni + 1, posFin)));
            }
            pos = posFin + 1;
        }
        
    }

    public boolean obtieneSig(int tipoSeccion) {
        while (true) {
            if (secciones.isEmpty()) {
                posFuente = sFuente.length();
                return false;
            }
            DatosSeccion seccion = secciones.peekFirst();
            if (seccion.tipo == tipoSeccion) {
                if (posFuente < seccion.posIni) {
                    posFuente = seccion.posIni;
                }
                return true;
            }
            secciones.pollFirst();
        }
    }

    public boolean brincaCad(String cad, int tipoSeccion) {
        while (obtieneSig(tipoSeccion)) {
            DatosSeccion seccion = secciones.peekFirst();
            String cadActual = seccion.cad;
            int posIni = posFuente - seccion.posIni;
            int pos = cadActual.indexOf(cad, posIni);
            if (pos >= 0) {
                posFuente = seccion.posIni + pos + cad.length();
                return true;
            }
            secciones.pollFirst();
        }
        return false;
    }

    public String getNextCadEnComillas() {
        DatosSeccion seccion = secciones.peekFirst();
        if (seccion == null) {
            posFuente = sFuente.length();
            return null;
        }
        if (posFuente > seccion.posIni) { //ye se usó
            secciones.pollFirst();
        }
        obtieneSig(DatosSeccion.ENTRECOMILLAS);
        seccion = secciones.pollFirst();
        if (seccion == null) {
            return null;
        }
        posFuente = seccion.posFin + 1;
        return seccion.cad;
    }
    
    public String getNextNomArch() {
        String nomArch = getNextCadEnComillas();
        if (nomArch == null) {
            posFuente = sFuente.length();
            return null;
        }
        int pos = nomArch.lastIndexOf('/');
        if (pos < 0) {
            return "";
        }
        nomArch = nomArch.substring(pos + 1);
        return nomArch;
    }
    
    public String getStrictNomArch() {
        DatosSeccion seccion = secciones.peekFirst();
        if (seccion == null) {
            return null;
        }
        if (seccion.tipo != DatosSeccion.ENTRECOMILLAS) {
            secciones.pollFirst();
            seccion = secciones.peekFirst();
            posFuente = seccion.posIni;
        }
        if (seccion.tipo != DatosSeccion.ENTRECOMILLAS) {
            return "";
        }
        
        String nomArch = seccion.cad;
        if (nomArch == null) {
            return null;
        }
        int pos = nomArch.lastIndexOf('/');
        if (pos < 0) {
            return "";
        }
        nomArch = nomArch.substring(pos + 1);
        return nomArch;
    }

    public void contenido() {
        int i = 1;
        for(DatosSeccion ds : secciones) {
            System.out.println("" + i++ + ":" + ds.tipo + ":" + ds.cad + ":");
        }
    }
}
