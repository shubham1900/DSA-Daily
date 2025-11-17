package com.lcwd.test;

//Leetcode -242 Valid anagram
/*Given two strings s and t, return true if t is an anagram of s, and false otherwise.
 Example 1:
Input: s = "anagram", t = "nagaram"
Output: true
Example 2:
Input: s = "rat", t = "car"
Output: false
Constraints:
1 <= s.length, t.length <= 5 * 104
s and t consist of lowercase English letters.*/

public class Strings_Anagram {
    public static void main(String[] args) {
        String s1 = "anagram";
        String s2 = "nagaram";
        System.out.println(isAnagram(s1, s2));
    }
    public static boolean isAnagram(String s, String t){
        if(s.length()!=t.length()){
            return false;
        }
        int [] count = new int [26];
        for(int i=0;i<s.length();i++) {
            count[s.charAt(i) - 'a']++;

        }
            for (int i = 0; i < t.length(); i++) {
                int index = t.charAt(i) - 'a';
                count[index]--;
           if(count[index]<0){
               return false;
           }

        }
        return true;
    }
}
