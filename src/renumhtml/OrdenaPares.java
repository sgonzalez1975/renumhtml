package renumhtml;

import java.lang.reflect.Array;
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
    public ArrayList<T> ordenaPares(List<Integer> lId, List<T> lObjLigado) {
        int cant = lId.size();        
        ArrayList<Dato> list = new ArrayList<>(cant);
        Iterator<Integer> itId = lId.iterator();
        Iterator<T> itObj = lObjLigado.iterator();
        while (itId.hasNext() && itObj.hasNext()) {
            Dato dat = new Dato(itId.next(), itObj.next());
            list.add(dat);
        }
        Collections.sort(list);
        ArrayList<T> lObj = new ArrayList<>(list.size());
        for(Dato<T> dat: list) {
            lObj.add(dat.d);
        }
        return lObj;
    }
    
    public ArrayList<T> ordenaParesNoRepet(List<Integer> lId, List<T> lObjLigado) {
        int cant = lId.size();        
        ArrayList<Dato> list = new ArrayList<>(cant);
        Iterator<Integer> itId = lId.iterator();
        Iterator<T> itObj = lObjLigado.iterator();
        while (itId.hasNext() && itObj.hasNext()) {
            Dato dat = new Dato(itId.next(), itObj.next());
            list.add(dat);
        }
        Collections.sort(list);
        ArrayList<T> lObj = new ArrayList<>(list.size());
        Integer prev = null;
        for(Dato<T> dat: list) {
            if (!Objects.equals(prev, dat.v)) {
                lObj.add(dat.d);
                prev = dat.v;
            }
        }
        return lObj;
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
