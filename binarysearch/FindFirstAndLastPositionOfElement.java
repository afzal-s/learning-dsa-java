package com.datastructurealgorithms.binarysearch;

import java.util.Arrays;

public class FindFirstAndLastPositionOfElement {
    public static void main(String[] args) {
        int[] array = {2, 3, 5, 7, 7, 7, 9, 14, 16, 18};
        int target = 7;
        int[] answerForFindFirstAndLastPositionOfElement = toFindFirstAndLastPositionOfElement(array, target);
        System.out.println(Arrays.toString(answerForFindFirstAndLastPositionOfElement));
    }

    private static int[] toFindFirstAndLastPositionOfElement(int[] array, int target) {
        int[] answer =  {-1, -1};
        int startIndex = toGetTheIndexValueOfTarget(array, target, true);
        int lastIndex = toGetTheIndexValueOfTarget(array, target, false);
        answer[0] = startIndex;
        answer[1] = lastIndex;
        return answer;
    }

    private static int toGetTheIndexValueOfTarget(int[] array, int target, boolean isToFindStartIndex) {
        int answer = -1;
        int start = 0;
        int end = array.length - 1;

        while (start <= end) {
            int middle = start + (end - start) / 2;

            if (target < array[middle]) {
                end = middle - 1;
            } else if (target > array[middle]) {
                start = middle + 1;
            } else {
                answer = middle;
                if (isToFindStartIndex)
                    end = middle - 1;
                else start = middle + 1;
            }
        }

        return answer;
    }

}
