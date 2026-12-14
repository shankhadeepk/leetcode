package com.leetcodeproj.leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Leetcode 560 - Count Subarray having sum k
 * follow - https://www.youtube.com/watch?v=KDH4mhFVvHw
 *
 * */
public class PrefixSum {

    public int subarraySum(int[] nums, int k) {

        int size = nums.length;
        // Create a prefix sum array
        int[] prefixSum = new int[size];
        Map<Integer,Integer> sumsFrequency = new HashMap<>();
        int count =0;

        prefixSum[0] = nums[0];
        for (int j=1;j<size;j++){
            prefixSum[j] = prefixSum[j-1] + nums[j];
        }
        System.out.println("Size="+size);
        for (int j=0;j<size;j++){
            System.out.print(prefixSum[j]+" ");
        }
        // Create a map which will store the prefix sum and frequency
        for (int n=0;n<size;n++){

            //System.out.println("prefixSum "+prefixSum[n]);
            // if Prefix sum and K is equal
            if(prefixSum[n] == k) count++;

            int val = prefixSum[n] - k;
            //Check if the difference PS[i]-k exists in Map
            if(sumsFrequency.containsKey(val)){
                int temp= sumsFrequency.get(val);
                count+= temp;
            }

            //Add the prefix Sum to Map
            if(sumsFrequency.containsKey(prefixSum[n])){
                int t = sumsFrequency.get(prefixSum[n]);
                sumsFrequency.put(prefixSum[n],++t);
            }else
                sumsFrequency.put(prefixSum[n],1);

        }

        return count;
    }
    public static void main(String[] args) {
        PrefixSum p = new PrefixSum();
        int[] nums = new int[]{9,4,0,20,3,10,5};
        p.subarraySum(nums,33);
    }
}
