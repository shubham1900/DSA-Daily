package com.lcwd.test;

import java.util.Arrays;

public class MergeSortedArray {
    public static void main(String[] args){
        int [] nums1 = {1,2,3,0,0,0};
        int [] nums2 = {2,5,6};
        int m = 3;
        int n = 3;
        merge(nums1,m,nums2,n);
        System.out.println(Arrays.toString(nums1));
    }
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1=m-1;
        int p2=n-1;
        int pM=m+n-1;

        while(p1>=0 && p2>=0){
            if(nums1[p1]>nums2[p2]){
                nums1[pM--]=nums1[p1--];
                }else{
                nums1[pM--]=nums2[p2--];
            }
        }




        /*for(int i=0;i<n;i++){
            nums1[m+i] = nums2[i];
            }
        Arrays.sort(nums1);*/
        }
    }
