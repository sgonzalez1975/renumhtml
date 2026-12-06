package renumhtml;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author User
 */
public class OrdenaPares<T> {
    private ArrayList<Dato> list = null;
    private boolean ordenados = false;
    
    public void ordenaPares(List<Integer> lId, List<T> lObjLigado) {
        int cant = lId.size();        
        list = new ArrayList<>(cant);
        Iterator<Integer> itId = lId.iterator();
        Iterator<T> itObj = lObjLigado.iterator();
        while (itId.hasNext() && itObj.hasNext()) {
            Dato dat = new Dato(itId.next(), itObj.next());
            list.add(dat);
        }
        Collections.sort(list);
        ordenados = true;
    }
    
    public ArrayList<T> getObjLigados() {
        ArrayList<T> lObj = new ArrayList<>(list.size());
        for(Dato<T> dat: list) {
            lObj.add(dat.d);
        }
        return lObj;
    }

    public void eliminaRepetidos() {
        ArrayList<Dato> listNueva = new ArrayList<>(list.size());
        Integer prev = null;
        for(Dato<T> dat: list) {
            if (!Objects.equals(prev, dat.v)) {
                listNueva.add(dat);
                prev = dat.v;
            }
        }
    }
    
    public int getCantConsecutivos() {
        int consec = 1;
        Integer prev = 0;
        Iterator<Dato> it = list.iterator();
        if (it.hasNext()) {
            prev = it.next().v;
        }
        while (it.hasNext()) {
            Integer sig = it.next().v;
            if (sig == prev + 1) {
                consec++;
                prev = sig;
            } else if (!Objects.equals(sig, prev)) {
                break;
            }
        }
        return consec;
    }

    public void eliminaNoConsecutivos() {
        ArrayList<Dato> listNueva = new ArrayList<>(list.size());
        Iterator<Dato> it = list.iterator();
        Integer prev = null;
        while (it.hasNext()) {
            Dato d = it.next();
            Integer sig = d.v;
            if (prev == null || sig == prev + 1) {
                prev = sig;
                listNueva.add(d);
            } else if (!Objects.equals(sig, prev)) {
                break;
            }
        }
        list = listNueva;
    }
    
    public class Dato<T2> implements Comparable<Dato> {
        public Integer v;
        public T2 d;
        public Dato(Integer valor, T2 dato) {
            v = valor;
            d = dato;
        }

        @Override
        public int compareTo(Dato o) {
            return Integer.compare(v, o.v);
        }
        
        public T2 getDato() {
            return d;
        }
    }
}