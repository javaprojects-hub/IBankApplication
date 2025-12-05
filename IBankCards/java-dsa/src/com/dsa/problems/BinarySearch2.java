package com.dsa.problems;

import java.util.Arrays;

public class BinarySearch2 {
    public static int binarSearch(int arr[], int low, int high, int target){
     if(low>high)
        return -1;

     int midIndex = low +(high-low)/2;
     if(arr[midIndex]==target){
         return midIndex;
     }
     else if (target>arr[midIndex]) {
         return binarSearch(arr, low, midIndex - 1, target);
     }
     else
     {
         return binarSearch(arr, midIndex+1, high, target);
     }

    }
    public static void main(String[] args) {
        int[] arr = {5,4,9,8,7,2,1,3,6};
        Arrays.sort(arr);
       int ans = binarSearch(arr, 0, arr.length-1, 9);
       if(ans == -1){
           System.out.println("Element not found");
       }
       else{
           System.out.println("Element found at index " + ans);
       }

    }
}
