// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
// Consegna 6: la Griglia<T>. Scadenza: domenica 29 novembre 2026. Il pezzo mancante: i campi e i corpi dei metodi.
package griglia;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
/**
 * Una griglia di righe × colonne caselle, per qualunque tipo di valore T. Ogni casella è vuota o
 * contiene un valore (mai null). Le righe e le colonne si contano da 0, dall'alto e da sinistra.
 *
 * IL PEZZO MANCANTE: i campi e i corpi dei metodi segnati «scrivete qui». I contratti sono nei commenti.
 * Non cambiate le intestazioni dei metodi (nome, parametri, tipo restituito) né quella della classe.
 */
public class Griglia<T> implements  Iterable<T>{
    // scrivete qui i campi che vi servono
    private int rig; //numero righe
    private int col; //numero colonne
    private List<T> lgriglia = new ArrayList<>(); 

    /**
     * Una griglia con tutte le caselle vuote. Se righe < 1 o colonne < 1 lancia IllegalArgumentException.
     */
    public Griglia(int righe, int colonne) {
        if (righe < 1 || colonne < 1) {
            throw new IllegalArgumentException("righe e colonne devono essere almeno 1");
        }
        rig = righe;
        col = colonne;
        for (int i = 0; i < rig*col; i++){
            lgriglia.add(null);
        }
    }
 
    @Override
    public Iterator<T> iterator() {
        ArrayList<T> piene = new ArrayList<>();
        for (int r = 0; r < getRighe(); r++)
            for (int c = 0; c < getColonne(); c++)
                if (!isVuota(r, c)) piene.add(get(r, c));
        return piene.iterator();
    }

    /** Quante righe ha la griglia. */
    public int getRighe() {
        return rig; // scrivete qui
    }

    /** Quante colonne ha la griglia. */
    public int getColonne() {
        return col; // scrivete qui
    }

    /** Vero se la casella (riga, colonna) è dentro la griglia. */
    public boolean isDentro(int riga, int colonna) {
        return riga >= 0 && riga < rig && colonna >= 0 && colonna < col; //scrivere qui
    }

    /** Il valore nella casella, null se è vuota. Se la casella è fuori lancia IllegalArgumentException. */
    public T get(int riga, int colonna) {
        if (!isDentro(riga, colonna)) {
            throw new IllegalArgumentException("La casella deve essere all'interno della griglia");
        }
        return lgriglia.get(riga*col + colonna); // scrivete qui
    }

    /**
     * Mette valore nella casella, al posto di quello che c'era. Se la casella è fuori, o valore è null,
     * lancia IllegalArgumentException e non cambia niente.
     */
    public void metti(int riga, int colonna, T valore) {
        if (!isDentro(riga, colonna)) {
            throw new IllegalArgumentException("La casella deve essere all'interno della griglia");
        }
        if (valore == null) {
            throw new IllegalArgumentException("Il valore non può essere null");
        }
        lgriglia.set(riga * col + colonna, valore);
    }

    /** Svuota la casella (se era già vuota non cambia niente). Se è fuori lancia IllegalArgumentException. */
    public void svuota(int riga, int colonna) {
        if (!isDentro(riga, colonna)) {
            throw new IllegalArgumentException("La casella deve essere all'interno della griglia");
        }
        lgriglia.set(riga*col + colonna, null); // scrivete qui
    }

    /** Vero se la casella è vuota. Se è fuori lancia IllegalArgumentException. */
    public boolean isVuota(int riga, int colonna) {
        if (!isDentro(riga, colonna)) {
            throw new IllegalArgumentException("La casella deve essere all'interno della griglia");
        }
        return lgriglia.get(riga*col + colonna) == null; // scrivete qui
    }

    /** Vero se nessuna casella è vuota. */
    public boolean isPiena() {
        for (int i = 0; i < rig*col; i++){
            if (lgriglia.get(i) == null){
                return false;
            }
        }
        return true; // scrivete qui
    }

    /**
     * I valori della riga, da sinistra a destra, con null per le caselle vuote. È una lista nuova: se poi
     * cambia la griglia, la lista non cambia; e se la lista si lascia cambiare, cambiarla non cambia la
     * griglia. Se la riga è fuori lancia IllegalArgumentException.
     */
    public List<T> riga(int riga) {
        if (!isDentro(riga, 0)) {
            throw new IllegalArgumentException("La riga deve essere all'interno della griglia");
        }
        List<T> vriga = new ArrayList<>();
        for (int i = 0; i < col; i++){
            vriga.add(lgriglia.get(riga*col + i));
        }
        return vriga; // scrivete qui
    }

    /**
     * I valori della colonna, dall'alto in basso, con null per le caselle vuote. È una lista nuova, come
     * per riga. Se la colonna è fuori lancia IllegalArgumentException.
     */
    public List<T> colonna(int colonna) {
        if (!isDentro(0, colonna)) {
            throw new IllegalArgumentException("La colonna deve essere all'interno della griglia");
        }
        List<T> vcolonna = new ArrayList<>();
        for (int i = 0; i < rig; i++){
            vcolonna.add(lgriglia.get(i*col + colonna));
        }
        return vcolonna; // scrivete qui
    }

    /**
     * Tutte le linee della griglia, ognuna una lista nuova come per riga (con null per le caselle vuote):
     * prima le righe (dalla 0), poi le colonne (dalla 0); se la griglia è quadrata, poi la diagonale da (0, 0) a
     * (righe - 1, colonne - 1) e quella da (0, colonne - 1) a (righe - 1, 0).
     */
    public List<List<T>> linee() {
        List<List<T>> vvlinee = new ArrayList<>(); 
        for (int i = 0; i < rig; i++){
            vvlinee.add(riga(i));
        }
        for (int i = 0; i < col; i++){
            vvlinee.add(colonna(i));
        }
        if (rig==col){
            List<T> vdiag = new ArrayList<>();
            List<T> vodiag = new ArrayList<>();
            for (int i = 0; i < col; i++){
                vdiag.add(get(i,i));
                vodiag.add(get(i, col-i-1));
            }
            vvlinee.add(vdiag);
            vvlinee.add(vodiag);
        }
        return vvlinee;// scrivete qui
    }

    /**
     * Il tris: guarda le linee nell'ordine di linee() e restituisce il valore della prima linea piena di valori
     * uguali (equals): ogni casella della linea è piena, e il suo valore è uguale a quello della prima casella.
     * Se nessuna linea è così, restituisce null.
     * Promette: non cambia la griglia.
     * Esempio: in una Griglia<Segno>, tris() è il segno che ha fatto tris, o null se nessuno l'ha fatto.
     */
    public T tris() {
        List<List<T>> vvlinee = linee();
        for (int i = 0; i < vvlinee.size(); i++){
            List<T> vlinea = vvlinee.get(i);
            T first = vlinea.get(0);
            boolean tutti = true;
            if (first!=null){
                for (int j = 0; j < vlinea.size(); j++){
                    if (!first.equals(vlinea.get(j))){
                        tutti = false;
                        break;
                    }
                }
                if (tutti){
                    return first;
                }
            }
        }
        return null; // scrivete qui
    }


    /** La griglia riga per riga, con un punto per le caselle vuote e i valori scritti con il loro toString. */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int r = 0; r < getRighe(); r++) {
            for (int c = 0; c < getColonne(); c++) {
                T x = get(r, c);
                s.append(c == 0 ? "" : " ").append(x == null ? "." : x.toString());
            }
            s.append("\n");
        }
        return s.toString();
    }
}
