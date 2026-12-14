package com.companies.questions.zuora;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * Leetcode 39: Combination Sum
 *
 * */
public class CombinationSum {

    void backTracking(int[] candidates, int target, int i, List<Integer> result,List<List<Integer>> finalResult){

        // Case 1: If target achieved
        if(target == 0){
            finalResult.add(new ArrayList<>(result));
            System.out.println("Final Result -"+finalResult);
            return;
        }
        // Case 2: If target crossed
        if(target < 0){
            return;
        }

        for (int j=i;j<candidates.length;j++){
            System.out.println("j "+j);
            System.out.println("Result -"+result);
            System.out.println("Candidates -"+Arrays.toString(candidates));
            System.out.println("++++++++++++++++++++++++++++++");
            result.add(candidates[j]);
            backTracking(candidates,target - candidates[j],j,result,finalResult);
            result.remove(result.size() - 1);
        }
    }

    public static void main(String[] args) {
        List<Integer> result = new ArrayList<>();
        List<List<Integer>> finalResult = new ArrayList<>();
        CombinationSum combinationSum=new CombinationSum();
        int[] candidates = new int[]{2,3,6,7};
        int target = 7;
        combinationSum.backTracking(candidates,target,0,result,finalResult);
    }

}
