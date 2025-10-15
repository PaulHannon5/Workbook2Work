package com.vehicle;

public class PalindromeProduct2 {
    public static void main(String[] args) {

        System.out.println("Palindrome for oatmeal bags");
        int largestPalindrome = 0;

        for (int oats = 10; oats <= 100; oats++) {
            for (int bags = 10; bags <= 100; bags++ ) {
                int oatsToBags = bags * oats;

                String forward = String.valueOf(oatsToBags);
                String backward = new StringBuilder(forward).reverse().toString();

                //Checking if Palindrome is true
                if (forward.equals(backward) && oatsToBags > largestPalindrome) {
                    largestPalindrome = oatsToBags;
                }
            }
        }
        System.out.println("The largest Palindrome is: " + largestPalindrome);
    }
}
