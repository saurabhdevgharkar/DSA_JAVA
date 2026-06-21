package com.dsa.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class SwapArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] arr = {1, 23, 67, 3, 9, 10};

        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        for(int i = 1; i< arr.length; i++) {
            if (start < end) {
                swap(arr, start, end);  
            }
            start++;
            end--;
        }
        
    }
    public static void swap(int[]arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}
