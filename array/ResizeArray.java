package com.datastructurealgorithms.array;

import java.util.Arrays;

public class ResizeArray {
    public static void main(String[] args) {
        int[] numbers = {1};
        int capacity = 10;
        
        ResizeArray resize = new ResizeArray();
        numbers = resize.resizeArray(numbers, capacity);
        System.out.println(Arrays.toString(numbers));
    }

    private int[] resizeArray(int[] numbers, int capacity) {
        int[] temp = new int[capacity];
        for (int i = 0; i < numbers.length; i++) {
            temp[i] = numbers[i];
        }
        return temp;
    }
}
