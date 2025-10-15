package com.vehicle;

public class PalindromeProduct {
    public static void main(String[] args) {
        int largestPalindrome = 0;

        for(int eWoks = 100; eWoks <= 999; eWoks++) {
            for (int stormTroopers = 100; stormTroopers <= 999; stormTroopers++) {
                int forceProduct = eWoks * stormTroopers;

                String forward = String.valueOf(forceProduct);
                String backward = new StringBuilder(forward).reverse().toString();

                if (forward.equals(backward) && forceProduct > largestPalindrome) {
                    largestPalindrome = forceProduct;
                }
            }
        }
        System.out.println(" The largest force balanced number is: " + largestPalindrome);
    }
}
