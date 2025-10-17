package com.datastructurealgorithms.array;

public class Palindrome {
    public static void main(String[] args) {
        String word = "P0";
        int start = 0;
        int end = word.length() - 1;

        Palindrome isPalindromeObj = new Palindrome();
        boolean isPalindrome = isPalindromeObj.isPalindrome(word, start, end);
        System.out.println(isPalindrome);
    }

    private boolean isPalindrome(String word, int start, int end) {
        word = word.toLowerCase().replaceAll("[^a-z]", "");
        char[] charArray = word.toCharArray();
        end = word.length() - 1;
        while (start < end) {
            if (charArray[start] != charArray[end]) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
