package com.datastructurealgorithms.mathematics;

public class FindMinimum {
    public static void main(String[] args) {
        int[] numbers = {5, 8, 3, 7, 89, 11};

        FindMinimum findMin = new FindMinimum();
        int minimum = findMin.findMinimum(numbers);
        System.out.println(minimum);
    }

    private int findMinimum(int[] numbers) {
        int minimum = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < minimum)
                minimum = numbers[i];
        }
        return minimum;
    }
}
