package com.leetcodeproj.leetcode;

import java.util.Arrays;
import java.util.Random;

/**
 * Reservoir Sampling
 *
 *
 * */
public class ReservoirSampling {


    public static void main(String[] args) {
          int[] samples = new int[]{1,2,3,4,5,6,7,8,9,10,11,12};
          int k = 5;
          int size = samples.length;
          selectKNumbers(samples,k,size);
    }

    private static void selectKNumbers(int[] samples, int k, int size) {

        int[] reservoir = new int[k];
        int i = 0;
        // Copying k elements from samples to reservoir
        for (i=0;i<k;i++)
            reservoir[i] = samples[i];

        Random random = new Random();

        // Selecting random numbers to fill th reservoir, the number will be less than
        for (;i<size;i++){
            int j = random.nextInt(i + 1);
            System.out.println("J ="+j);
            if(j<k)
                reservoir[j] = samples[i];
        }

        System.out.println("K random elements");
        System.out.println(Arrays.toString(reservoir));
    }

}
