package com.datastructurealgorithms.mathematics;

public class FindMaximum {
    public static void main(String[] args) {
        int[] numbers = {5, 8, 3, 7, 89, 11};

        FindMaximum findMax = new FindMaximum();
        int maximum = findMax.findMaximum(numbers);
        System.out.println(maximum);
    }

    private int findMaximum(int[] numbers) {
        int maximum = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > maximum)
                maximum = numbers[i];
        }
        return maximum;
    }
}