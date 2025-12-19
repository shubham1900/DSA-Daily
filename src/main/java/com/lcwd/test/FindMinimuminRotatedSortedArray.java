package com.lcwd.test;

public class FindMinimuminRotatedSortedArray {
    public static void main(String[] args) {
        int[] arr = {3,4,5,1,2};
        System.out.println(findMin(arr));
    }
    public static int findMin(int [] n){
        int left=0;
        int right=n.length-1;
        while(left<right){
            int mid=(left+right)/2;
            if(n[mid]>n[right]) {
                left = mid + 1;
            }
            else{
                right=mid;
            }
        }
        return n[left];
    }
}
