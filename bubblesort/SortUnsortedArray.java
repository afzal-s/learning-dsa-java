package com.datastructurealgorithms.bubblesort;

import java.util.Arrays;

public class SortUnsortedArray {

    public static void main(String[] args) {
        int[] array = {7, 73, 63, 1, 3, 6, 65};
        sortUnsortedArrayUsingBubbleSort(array);
        System.out.println(Arrays.toString(array));
    }

    private static void sortUnsortedArrayUsingBubbleSort(int[] array) {
        for (int indexOne = 0; indexOne < array.length; indexOne++) {
            for (int indexTwo = 1; indexTwo < array.length - 1; indexTwo++) {
                if (array[indexTwo] < array[indexTwo - 1]) {
                    int temp = array[indexTwo];
                    array[indexTwo] = array[indexTwo - 1];
                    array[indexTwo - 1] = temp;
                }
            }
        }
    }
}
