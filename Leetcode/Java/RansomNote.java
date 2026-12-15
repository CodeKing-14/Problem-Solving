/*
Given two strings ransomNote and magazine, return true if ransomNote can be constructed by using the letters from magazine and false otherwise.

Each letter in magazine can only be used once in ransomNote.

 

Example 1:

Input: ransomNote = "a", magazine = "b"
Output: false
Example 2:

Input: ransomNote = "aa", magazine = "ab"
Output: false
Example 3:

Input: ransomNote = "aa", magazine = "aab"
Output: true
*/

import java.util.*;

public class RansomNote {
    public static void main(String[] args) {
        Solution obj = new Solution();
        String ransomNote = "aab";
        String magazine = "baa";
        System.out.println(obj.canConstruct(ransomNote, magazine));
    }
}

class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> megaHash = new HashMap<>();

        for(char c : magazine.toCharArray()) {
            megaHash.put(c, megaHash.getOrDefault(c, 0) + 1);
        }
        for(char c : ransomNote.toCharArray()) {
            if(!megaHash.containsKey(c) || megaHash.get(c) <= 0) {
                return false;
            }
            megaHash.put(c, megaHash.get(c) - 1);
        }
        return true;
    }
}