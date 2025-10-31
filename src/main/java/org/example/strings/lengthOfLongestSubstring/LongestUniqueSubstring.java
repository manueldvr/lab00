package org.example.strings.lengthOfLongestSubstring;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * To solve the problem of finding the longest substring without duplicate characters in a string, ignoring case.
 * Entrada: "AbCdaBcBB"
 * Salida:"AbCd" → longitud = 4

 * Usaremos el algoritmo de ventana deslizante (sliding window):

 * - Convertimos la cadena a minúsculas para ignorar mayúsculas/minúsculas.
 * - Usamos un Map<Character, Integer> para guardar la última posición donde apareció cada carácter.
 * - Mantenemos dos punteros:
 *      - inicio → indica el comienzo de la ventana actual sin duplicados.
 *      - i → recorre la cadena carácter por carácter.
 * - Si encontramos un carácter repetido dentro de la ventana, movemos inicio justo después de su última aparición.
 * - Vamos actualizando la longitud máxima y la posición de la mejor subcadena.
 *
 * Complejidad
 *      Tiempo: O(n) — recorre la cadena una sola vez.
 *      Espacio: O(min(n, m)) — donde m es el tamaño del alfabeto.
 */
public class LongestUniqueSubstring {

    /**
     *
     * @param texto
     * @return
     */
    public String subcadenaMasLargaSinDuplicados(String texto) {
        if (texto == null || texto.isEmpty())
            return "";
        String lower = texto.toLowerCase();
        Map<Character, Integer> ultimaPos = new HashMap<>();
        int inicio      = 0;
        int maxLongitud = 0;
        int inicioMax   = 0;
        for (int i = 0 ;  i < lower.length()  ; i++) {
            char c = lower.charAt(i);
            if (ultimaPos.containsKey(c) && ultimaPos.get(c) >= inicio)
                inicio = ultimaPos.get(c) + 1;
            ultimaPos.put(c, i);
            int longitudActual = i - inicio + 1;
            if (longitudActual > maxLongitud) {
                maxLongitud = longitudActual;
                inicioMax = inicio;
            }
        }
        return texto.substring(inicioMax, inicioMax + maxLongitud);
    }

    /**
     * Subcadena más larga con exactamente k caracteres distintos
     * @param texto input
     * @param k caracteres diferentes
     * @return subcadena
     */
    public String subcadenaMasLargaSinDuplicados(String texto, int k) {
        if (texto == null || texto.isEmpty())
            return "";
        String lower = texto.toLowerCase();
        Map<Character, Integer> ultimaPos = new HashMap<>();
        int inicio      = 0;
        int maxLongitud = 0;
        int inicioMax   = 0;
        for (int i = 0 ;  i < lower.length()  ; i++) {
            char c = lower.charAt(i);
            if (ultimaPos.containsKey(c) && ultimaPos.get(c) >= inicio)
                inicio = ultimaPos.get(c) + 1;
            ultimaPos.put(c, i);
            int longitudActual = i - inicio + 1;
            if ((longitudActual > maxLongitud) && (maxLongitud < k)){
                maxLongitud = longitudActual;
                inicioMax = inicio;
            }
        }
        return texto.substring(inicioMax, inicioMax + maxLongitud);
    }

    /**
     * Subcadena más larga sin repetir palabras.
     * En lugar de caracteres, el criterio se aplica a palabras dentro de una oración.
     * @param texto input
     * @return output
     */
    public String subcadenaMasLargaSinDuplicarPalabras(String texto) {
        if (texto == null || texto.isEmpty())
            return "";
        String[] palabras = texto.toLowerCase().split("\\s+");
        Map<String, Integer> ultimaPos = new HashMap<>();
        int inicio      = 0;
        int maxLongitud = 0;
        int inicioMax   = 0;
        for (int i = 0 ;  i < palabras.length  ; i++) {
            String palabra = palabras[i];
            if (ultimaPos.containsKey(palabra) && ultimaPos.get(palabra) >= inicio)
                inicio = ultimaPos.get(palabra) + 1;
            ultimaPos.put(palabra, i);
            int longitudActual = i - inicio + 1;
            if (longitudActual > maxLongitud){
                maxLongitud = longitudActual;
                inicioMax = inicio;
            }
        }
        String resultado = String.join(" ",
                Arrays.copyOfRange(palabras, inicioMax, inicioMax + maxLongitud));
        return resultado;
    }
}