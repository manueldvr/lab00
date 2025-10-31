package org.example.strings.lengthOfLongestSubstring;

import java.util.HashMap;

public class Solution02 {

    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        // HashMap to store the last index of each character (lowercase)
        HashMap<Character, Integer> map = new HashMap<>();
        int maxLength = 0;
        int left = 0;

        // Iterate through the string using right pointer
        for (int right = 0; right < s.length(); right++) {
            char currentChar = Character.toLowerCase(s.charAt(right));

            if (map.containsKey(currentChar) && map.get(currentChar) >= left) {
                left = map.get(currentChar) + 1;
            }
            map.put(currentChar, right);
            // Update maxLength if current window is larger
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}