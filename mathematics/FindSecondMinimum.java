package com.datastructurealgorithms.mathematics;

public class FindSecondMinimum {
    public static void main(String[] args) {
        int[] numbers = {5, 8, 3, 7, 89, 11};

        FindSecondMinimum findSecMin = new FindSecondMinimum();
        int secMinimum = findSecMin.findSecondMinimum(numbers);
        System.out.println(secMinimum);
    }

    private int findSecondMinimum(int[] numbers) {
        int minimum = Integer.MAX_VALUE;
        int secondMinimum = Integer.MAX_VALUE;
        
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < minimum) {
                secondMinimum = minimum;
                minimum = numbers[i];
            } else if (numbers[i] < secondMinimum && numbers[i] != minimum) {
                secondMinimum = numbers[i];
            }
        }
        return secondMinimum;
    }
}
