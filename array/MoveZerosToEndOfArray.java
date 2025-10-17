package com.datastructurealgorithms.array;

import java.util.Arrays;

public class MoveZerosToEndOfArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 0, 3, 0, 5, 0};

        MoveZerosToEndOfArray moveZeros = new MoveZerosToEndOfArray();
        int[] mZeros = moveZeros.moveZeros(numbers, numbers.length);
        System.out.println(Arrays.toString(mZeros));
    }

    private int[] moveZeros(int[] numbers, int length) {
        int j = 0;

        for (int i = 0; i < length; i++) {
            if (numbers[i] != 0 && numbers[j] == 0) {
                int temp = numbers[i];
                numbers[i] = numbers[j];
                numbers[j] = temp;
            }

            if (numbers[j] != 0) {
                j++;
            }
        }
        return numbers;
    }
}
