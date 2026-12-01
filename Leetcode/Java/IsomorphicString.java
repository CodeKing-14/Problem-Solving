/*
 * Given two strings s and t, determine if they are isomorphic.

Two strings s and t are isomorphic if the characters in s can be replaced to get t.

All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.

 

Example 1:

Input: s = "egg", t = "add"

Output: true

Explanation:

The strings s and t can be made identical by:

Mapping 'e' to 'a'.
Mapping 'g' to 'd'.
Example 2:

Input: s = "f11", t = "b23"

Output: false

Explanation:

The strings s and t can not be made identical as '1' needs to be mapped to both '2' and '3'.

Example 3:

Input: s = "paper", t = "title"

Output: true

*/

import java.util.*;

public class IsomorphicString {
  public static void main(String[] args) {
    Solution obj = new Solution();
    String s = "egg";
    String t = "add";

    System.out.println(obj.isIsomorphic(s, t));
  }
}

class Solution {
  public boolean isIsomorphic(String s, String t) {
    Map<Character, Integer> m1 = new HashMap<>();
    Map<Character, Integer> m2 = new HashMap<>();

    for (int i = 0; i < s.length(); i++) {

      if (!m1.containsKey(s.charAt(i))) {
        m1.put(s.charAt(i), i);
      }

      if (!m2.containsKey(t.charAt(i))) {
        m2.put(t.charAt(i), i);
      }

      if (!m1.get(s.charAt(i)).equals(m2.get(t.charAt(i)))) {
        return false;
      }
    }
    return true;
  }
}
