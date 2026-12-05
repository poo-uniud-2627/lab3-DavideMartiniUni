package griglia;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class IteratoreGriglia<T> implements Iterator<T> {
    private final Griglia<T> griglia;
    private int riga = 0;     // la prossima casella piena
    private int colonna = 0;

    public IteratoreGriglia(Griglia<T> griglia) {
        this.griglia = griglia;
        avanzaAllaProssimaPiena();
    }

    @Override
    public boolean hasNext() {
        return riga < griglia.getRighe();
    }

    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Non ci sono altri elementi nella griglia.");
        }
        T valore = griglia.get(riga, colonna);
        colonna++;
        avanzaAllaProssimaPiena();
        return valore;
    }

    private void avanzaAllaProssimaPiena() {
        int numRighe = griglia.getRighe();
        int numColonne = griglia.getColonne();

        while (riga < numRighe) {
            while (colonna < numColonne) {
                if (griglia.get(riga, colonna) != null) {
                    return;
                }
                colonna++;
            }
            riga++;
            colonna = 0;
        }
    }
}