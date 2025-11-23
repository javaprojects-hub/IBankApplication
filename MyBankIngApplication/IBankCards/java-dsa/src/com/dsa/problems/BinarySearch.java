package com.dsa.problems;

import java.util.Arrays;

public class BinarySearch {

    public static int binarySearch(int[] arr, int target){
        int start =0;
        int end = arr.length-1;
        while(start<=end){
            int midIndex = start+(end-start)/2;
            if(arr[midIndex]==target){
                return midIndex;
            }
            else if(arr[midIndex]<target){
               start = midIndex+1;
            }
            else{
                end = midIndex-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {5,4,9,8,7,2,1,3,6};
        Arrays.sort(arr);
       int ans = binarySearch(arr, 9);
       if(ans == -1){
           System.out.println("Element not found");
       }
       else{
           System.out.println("Element found at index " + ans);
       }

    }
}
