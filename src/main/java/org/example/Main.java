package org.example;

import org.example.strings.lengthOfLongestSubstring.LongestUniqueSubstring;
import org.example.strings.lengthOfLongestSubstring.Solution01;
import org.example.strings.lengthOfLongestSubstring.Solution02;
import org.example.strings.lengthOfLongestSubstring.Solution03;
import org.example.strings.longestRepeatingCharReplacement.Solution04;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.print("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }

        Solution01 s1 = new Solution01();
        Solution02 s2 = new Solution02();
        Solution03 s3 = new Solution03();
        Solution04 s4 = new Solution04();
        LongestUniqueSubstring s5 = new LongestUniqueSubstring();

        String input = "abcABCbbrtyuiR";
        String input4 = "aAbBBcC";
        String input5 = "xAbCdaBcBBabcabcdfr";

        int  max = s2.lengthOfLongestSubstring(input);
        System.out.println("Max : " + max + " length : " + max);

        String result = s3.longestSubstringWithoutDuplicates(input);
        System.out.println("Result : " + result + " length : " + result.length());

        result = s4.findDuplicatesOfSize(input4, 3);
        System.out.println("Result : " + result + " length : " + result.length());

        result = s4.findDuplicatesOfSize(input4, 3);
        System.out.println("Result : " + result + " length : " + result.length());

        result = s5.subcadenaMasLargaSinDuplicados(input5);
        System.out.println("Result : " + result + " length : " + result.length());

        result = s5.subcadenaMasLargaSinDuplicados(input5, 3);
        System.out.println("Result : " + result + " length : " + result.length());

        //String frase1 ="uno dos tres dos uno";
       // String frase1 = "El sol brilla y el sol calienta";
        String frase1 = "Hola hola hola";

        result = s5.subcadenaMasLargaSinDuplicarPalabras(frase1);
        System.out.println("Result : " + result + " length : " + result.length());
    }
}