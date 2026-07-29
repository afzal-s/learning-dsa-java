/*

Merge Two Sorted Arrays
Problem:
	You are given two sorted arrays.
	Merge them into one sorted array.
Example:
	arr1 = [1, 3, 5]
	arr2 = [2, 4, 6]
Output:
	[1, 2, 3, 4, 5, 6]

*/

import java.util.Arrays;

public class MergeTwoSortedArrays {
	
	public static void main(String[] args) {
		
		int[] arr1 = {1, 3, 5};
		int[] arr2 = {2, 4, 6};
		
		int[] result = mergeTwoArrays(arr1, arr2);
		System.out.println(Arrays.toString(result));
		
	}
	
	public static int[] mergeTwoArrays(int[] arr1, int[] arr2) {

		int i = 0;
		int j = 0;
		int k = 0;
		int[] result = new int[arr1.length + arr2.length];

		while (i < arr1.length && j < arr2.length) {
			
			if(arr1[i] <= arr2[j]) { // 1 < 2
				result[k] = arr1[i];
				i++;
			} else {
				result[k] = arr2[j];
				j++;
			}
			
			k++;
		}
		
		while (i < arr1.length) {
			result[k] = arr1[i];
			i++;
			k++;
		}
		
		while (j < arr2.length) {
			result[k] = arr2[j];
			j++;
			k++;
		}
		
		return result;
	}
}