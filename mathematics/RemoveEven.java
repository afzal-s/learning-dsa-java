package com.datastructurealgorithms.mathematics;

import java.util.Arrays;

public class RemoveEven {
    public static void main(String[] args) {
        RemoveEven oddNumbers = new RemoveEven();
        int[] rs = oddNumbers.removeEven(new int[]{2, 3, 4, 5, 6, 7});
        System.out.println(Arrays.toString(rs));
    }

    private int[] removeEven(int[] arr) {
        int oddCount = 0;
        for (int i : arr) {
            if (i % 2 != 0)
                oddCount++;
        }

        int[] result = new int[oddCount];
        int idx = 0;
        for (int j : arr) {
            if (j % 2 != 0) {
                result[idx] = j;
                idx++;
            }
        }
        return result;
    }
}
