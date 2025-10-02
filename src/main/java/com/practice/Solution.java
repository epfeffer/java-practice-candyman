package com.practice;

public class Solution {
    static final CandyMan candyMan = new CandyMan();

    public static void main(String[] args) {
        System.out.println("\nLet's start by adding some random candies...");
        candyMan.addRandomCandies();
        System.out.println("\tTotal # of candies:\t" + candyMan.getTotalAmount());
        System.out.println("\tAvg candy size:\t" + candyMan.getAverageSize());
        System.out.println("\tChance of pulling a red candy:\t" + candyMan.getRedCandyChance());
        System.out.println("\nLet's get a random piece of candy...");
        CandyStick candy = candyMan.getARandomCandy();
        System.out.println("\tCandy:\t" + candy.toString());
        System.out.println("\tTotal # of candies:\t" + candyMan.getTotalAmount());
    }
}