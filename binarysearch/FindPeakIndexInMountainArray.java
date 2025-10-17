package com.datastructurealgorithms.binarysearch;

public class FindPeakIndexInMountainArray {


    public static void main(String[] args) {
        int[] array = {1,2,3,2,1};
        int result = getPeakElement(array);
        System.out.println(result);
    }
    private static int getPeakElement(int[] array) {
        int start = 0;
        int end = array.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (array[mid] > array[mid + 1]) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }
}
