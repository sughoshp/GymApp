package com.example.gym;

import java.util.ArrayList;
import java.util.List;

public class Solve {
    public int[] missingKeys(int k, int[] arr){
        int len = arr.length;
        int[] fin = new int[len];
        fin[0] = Math.abs(arr[len-1] - arr[1]);
        fin[len-1] = Math.abs(arr[0] - arr[len-2]);

        for (int i = 1; i < len-1; i++) {
            int temp;
            temp = Math.abs(arr[i-1] - arr[i+1]);
            fin[i] = temp;
        }
        return fin;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k = 3;
        Solve solve = new Solve();
        int[] val = solve.missingKeys(k, arr);
        for (int i : val) {
            System.out.print(i + ", ");
        }

    }
}
