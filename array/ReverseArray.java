package com.datastructurealgorithms.array;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] numbers = {2, 3, 6, 8, 5, 1};
        int start = 0;
        int end = numbers.length - 1;

        ReverseArray revArray = new ReverseArray();
        int[] res = revArray.reverseArray(numbers, start, end);
        System.out.println(Arrays.toString(res));
    }

    private int[] reverseArray(int[] numbers, int start, int end) {
        while (start < end) {
            int temp = numbers[start];
            numbers[start] = numbers[end];
            numbers[end] = temp;
            start++;
            end--;
        }
        return numbers;
    }
}
