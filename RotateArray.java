/*
189. Rotate Array

Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.

Example 1:

Input: nums = [1,2,3,4,5,6,7], k = 3
Output: [5,6,7,1,2,3,4]
Explanation:
rotate 1 steps to the right: [7,1,2,3,4,5,6]
rotate 2 steps to the right: [6,7,1,2,3,4,5]
rotate 3 steps to the right: [5,6,7,1,2,3,4]
Example 2:

Input: nums = [-1,-100,3,99], k = 2
Output: [3,99,-1,-100]
Explanation: 
rotate 1 steps to the right: [99,-1,-100,3]
rotate 2 steps to the right: [3,99,-1,-100]
*/

import java.util.Arrays;

public class RotateArray {
	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5};
		// leftRotate(arr, 5, 2);
		rightRotate(arr, 5, 2);
		System.out.println(Arrays.toString(arr));
	}
	
	private static void leftRotate(int[] arr, int n, int j) {
		rev(arr, 0, j - 1);
		rev(arr, j, n - 1);
		rev(arr, 0, n - 1);
	}
	
	private static void rightRotate(int[] arr, int n, int j) {
		rev(arr, 0, n - 1);
		rev(arr, 0, j - 1);
		rev(arr, j, n - 1);
	}
	
	private static void rev(int[] arr, int i, int j) {
		while (i <= j) {
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			i++;
			j--;
		}
	}
}