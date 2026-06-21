package com.dsa.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Array2D {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int [][] arr = new int[3][3];

        for(int i=0; i<arr.length; i++) {
            for(int j=0; j<arr[i].length; j++) {
                arr[i][j] = in.nextInt();
            }
        }

        // for(int i=0; i<arr.length; i++) {
        //     System.out.println(Arrays.toString(arr[i]));
        // }

        for(int [] row : arr) {
            System.out.println(Arrays.toString(row));
        }
    }
}
