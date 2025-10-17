package com.datastructurealgorithms.binarysearch;

public class FindPositionOfElementInInfiniteArray {
    public static void main(String[] args) {
        int[] array = {2, 3, 5, 6, 7, 8, 9, 14, 16, 18, 20, 21, 24, 28, 31, 34, 36, 38};
        int target = 24;
        int result = getPositionOfElement(array, target);
        System.out.println(result);
    }

    private static int getPositionOfElement(int[] array, int target) {
        int start = 0;
        int end = 1;

        while (target > array[end]) {
            int temp = end + 1; // New start
            end = end + (end - start + 1) * 2;
            start = temp;
        }
        return getTarget(array, target, start, end);
    }

    private static int getTarget(int[] array, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < array[start]) {
                end = mid - 1;
            } else if (target > array[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }


}
