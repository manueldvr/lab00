package org.example.strings.lengthOfLongestSubstring;

import java.util.HashSet;

/**
 * To solve the problem of finding the length of the longest substring without duplicate characters in a string,
 * ignoring case sensitivity in Java, we can use a sliding window approach with a hash set to track unique characters.
 * Since the problem specifies ignoring case sensitivity,
 * we'll convert characters to lowercase for comparison to treat 'A' and 'a' as the same.
 */
public class Solution01 {


    public String lengthOfLongestSubstring(String s) {

        if (s == null || s.length() == 0) {
            return "";
        }

        // Use a HashSet to store characters in the current window
        HashSet<Character> set = new HashSet<>();
        String result = new String();
        int maxLenght = 0;
        int left = 0;


        // Iterate through the string using right pointer
        for (int right = 0 ; right < s.length() ; right++) {
            char currentChar = Character.toLowerCase(s.charAt(right));

            while (set.contains(currentChar)) {
                set.remove(Character.toLowerCase(s.charAt(left)));
                left++;
            }

            set.add(currentChar);

            maxLenght = Math.max(maxLenght, right-left+1);
            result = s.substring(left, right+1);
        }
        return result;
    }
}