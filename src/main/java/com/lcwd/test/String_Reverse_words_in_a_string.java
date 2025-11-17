package com.lcwd.test;

public class String_Reverse_words_in_a_string {
    public static void main(String[] args) {
        String s = "the sky is blue";
        System.out.println(reverseWords(s));
    }
    public static String reverseWords(String s) {
        String [] words=s.trim().split(" ");
        StringBuilder result = new StringBuilder();
        for(int i=words.length-1;i>=0;i--){
            result=result.append(words[i]).append(" ");

        }
        return result.toString().trim();

    }
}
