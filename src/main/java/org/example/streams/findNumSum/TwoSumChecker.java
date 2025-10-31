package org.example.streams.findNumSum;

public interface TwoSumChecker {

    /**
     * recibe un integer m y lo guarda en memoria.
     * @param m integer
     */
    void add(int m);

    /**
     * recibe un integer n. Devuelve true si y sólo si existen dos elementos a y b
     * que fueron previamente agregados usando add() tales que, sumados,
     * son iguales a n. Si no, devuelve false.
     * @param n integer
     * @return
     */
    boolean check(int n);
}