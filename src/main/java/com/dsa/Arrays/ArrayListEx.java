package com.dsa.Arrays;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i< 5; i++) {
            list.add(sc.nextInt());
        }

        for(int i = 0; i< 5; i++) {
            System.out.println(list.get(i));
        }
    }
}
