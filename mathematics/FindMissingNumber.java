package com.datastructurealgorithms.mathematics;

public class FindMissingNumber {
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,8,6,7,9,5};

        FindMissingNumber missingNumber = new FindMissingNumber();
        int result = missingNumber.findMissingNumber(numbers);
        System.out.println(result);
    }

    private int findMissingNumber(int[] numbers) { // Formula -> n x (n + 1) / 2
        int arrLength = numbers.length + 1;
        int sum = arrLength * (arrLength + 1) / 2;
        for (int num : numbers)
            sum = sum - num;
        return sum;
    }
}
