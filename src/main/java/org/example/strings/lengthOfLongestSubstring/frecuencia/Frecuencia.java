package org.example.strings.lengthOfLongestSubstring.frecuencia;

import java.util.HashMap;
import java.util.HashSet;

/**
 * Contains Duplicate Characters in a Window
 * (¿Contiene caracteres duplicados en una ventana?)
 *
 * Descripción: Dado un string s y un entero k, determina si existe alguna subcadena
 * de longitud k que contenga caracteres duplicados (ignorando mayúsculas/minúsculas).
 * Devuelve la primera subcadena de longitud k que tenga duplicados o indica que no existe.
 * Ejemplo:
 * Entrada:  s = "aAbBcC",  k = 3
 * Salida: "aAb" (contiene 'a' y 'A', duplicados al ignorar mayúsculas/minúsculas)
 */
public class Frecuencia {


    public String findDuplicatesOfSize(String input, int k) {
        if (input==null || input.isEmpty())
            return "";
        HashMap<Character, Integer> dic = new HashMap<>();
        boolean hasDuplicate = false;
        int left = 0;
        int right = 0;
        for (right = 0 ; right < input.length() ; right++) {
            char c = Character.toLowerCase(input.charAt(right));
            if (dic.containsKey(c)){
                int v = dic.get(c);
                dic.put(c,++v);
            }else {
                dic.put(c,1);
            }




        }
        return "";
    }
}
