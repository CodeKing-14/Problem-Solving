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

public class RansomNote {
    public static void main(String[] args) {
        Solution obj = new Solution();
        String ransomNote = "aa";
        String magazine = "aab";
        System.out.println(obj.canConstruct(ransomNote, magazine));
    }
}

class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        
    }
}