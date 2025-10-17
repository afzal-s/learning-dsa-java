package com.datastructurealgorithms.mathematics;

public class FindSecondMaximum {
    public static void main(String[] args) {
        int[] numbers = {5, 8, 3, 7, 89, 11};

        FindSecondMaximum findSecMax = new FindSecondMaximum();
        int secMaximum = findSecMax.findSecondMaximum(numbers);
        System.out.println(secMaximum);
    }

    private int findSecondMaximum(int[] numbers) {
        int maximum = Integer.MIN_VALUE;
        int secondMaximum = Integer.MIN_VALUE;
        
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > maximum) {
                secondMaximum = maximum;
                maximum = numbers[i];
            } else if (numbers[i] > secondMaximum && numbers[i] != maximum) { // numbers[i] != maximum -> Same maximum numbers
                secondMaximum = numbers[i];
            }
        }
        return secondMaximum;
    }
}
