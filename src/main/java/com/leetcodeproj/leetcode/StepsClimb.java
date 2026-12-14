package com.leetcodeproj.leetcode;

/**
 *
 * Leetcode 70 : Climbing Stairs
 *
 * */
public class StepsClimb {

    public int climbStairs(int n) {
        int[] ele = new int[n+1];
        ele[1] = 1;
        ele[2] = 2;
        for (int i=3; i<= n ; i++){
           ele[i] = ele[i-1] + ele[i-2];
        }
        return ele[n];
    }

    public static void main(String[] args) {
        int n = 5;
        StepsClimb stepsClimb= new StepsClimb();
        System.out.println(" Result of elements "+n+" = "+stepsClimb.climbStairs(n));
    }
}
