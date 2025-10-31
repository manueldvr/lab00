package org.example.strings.lengthOfLongestSubstring;

import java.util.HashMap;

/**
 * To solve the problem of finding the longest substring without duplicate characters in a string, ignoring case
 */
public class Solution03 {

    /**
     * To solve the problem of finding the longest substring without duplicate characters in a string.
     * @param input string to be processed
     * @return longest substring without duplicates
     */
    public String longestSubstringWithoutDuplicates(String input) {
        //
        if (input == null || input.isEmpty()) {
            return "";
        }
        // HashMap like a dictionary to store the last index of each character (lowercase)
        HashMap<Character, Integer> dict = new HashMap<>();
        int maxLength = 0;
        int left = 0;
        int maxLeft = 0;  // Start index of the longest substring
        int maxRight = 0; // End   index of the longest substring
        //
        for (int right = 0 ; right < input.length() ; right++) {
            char current = Character.toLowerCase(input.charAt(right));
            // If character exists in map and its index is >= left, move left pointer
            if (dict.containsKey(current) && dict.get(current) >= left) {
                left = dict.get(current) + 1;
            }
            //update the character's last index
            dict.put(current, right);
            // Update maxLength and indices if current window is larger
            int currentLength = right - left + 1;
            if (currentLength > maxLength) {
                maxLength = currentLength;
                maxLeft = left;
                maxRight = right;
            }
        }
        return input.substring(maxLength, maxRight + 1);
    }
}