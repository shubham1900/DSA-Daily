package com.lcwd.test;

import java.util.*;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};
        System.out.println(containsDuplicate(nums));
    }

    /*---Sorting---*/
    public static boolean containsDuplicate(int[] nums){
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=0;i<n-1;i++){
            if(nums[i]==nums[i+1]) return true;
        }
        return false;
    }



/*    *//*---HashMap solution---*//*
public static boolean containsDuplicate(int[] nums){
    HashMap<Integer,Integer>map=new HashMap<>();
    for(int num:nums){
        if(map.containsKey(num)) return true;
        map.put(num,1);
    }
    return false;
}*/


    /*
/*---HashSet solution---*//*

    public static boolean containsDuplicate(int[] nums) {
        HashSet <Integer> seen = new HashSet<>();
        for(int num:nums){
            if(seen.contains(num)) return true;
            seen.add(num);
        }
        return false;
    }
*/


 /*  ---Brute force--

  public static boolean containsDuplicate(int[] nums) {
    int n=nums.length;
        for(int i =0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]){
                    return true;
                }
            }
        }
        return false;
    }*/
}
