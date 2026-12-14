package com.concepts.recursion;

public class Recursion {

    public static void print(int n){
        if(n==0)
            return;

        System.out.println(n);
        print(n-1);
    }

    public static void main(String[] args) {
        print(10);
    }
}
