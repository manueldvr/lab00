package org.example.streams.findNumSum;

import java.util.ArrayList;
import java.util.List;

/**
 * Enunciado (resumen)
 * .
 * add(int m) → Guarda un número en memoria.
 * check(int n) → Devuelve true si existen dos números previos a y b (pueden ser iguales) tales que a + b == n.
 * .
 * Nota: No se especifica si se permiten duplicados. Asumiremos que sí se permiten
 * (p.ej. add(1); add(1); check(2) → true).
 *
 * Complejidad: add: O(1), check: O(n²)
 * Espacio: O(n)
 */
public class NaiveTwoSumChecker implements TwoSumChecker{


    private final List<Integer> numbers = new ArrayList<>();


    /**
     * add
     * @param m integer
     */
    @Override
    public void add(int m) {
        numbers.add(m);
    }

    /**
     * Check implementation.
     * @param n integer
     * @return boolean
     */
    @Override
    public boolean check(int n) {
        int size = numbers.size();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i != j && numbers.get(i) + numbers.get(j) == n) {
                    return true;
                }
            }
        }
        return false;
    }
}