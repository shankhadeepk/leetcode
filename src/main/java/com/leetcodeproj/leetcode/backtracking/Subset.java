package com.leetcodeproj.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

public class Subset {

    public List<List<Integer>> subsets(int[] nums){
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subSet = new ArrayList<>();
        subSet(nums,subSet,result,0);
        return result;
    }

    void subSet(int[] nums, List<Integer> subSet,List<List<Integer>> solution,int index){
        if(index == nums.length){
            solution.add(new ArrayList<>(subSet));
            return;
        }

        // include current element
        subSet.add(nums[index]);
        subSet(nums,subSet,solution,index + 1);

        //exclude current element
        subSet.remove(subSet.size() - 1);
        subSet(nums,subSet,solution,index + 1);
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1,2,3};
        Subset subset = new Subset();
        System.out.println(subset.subsets(nums));
    }
}
