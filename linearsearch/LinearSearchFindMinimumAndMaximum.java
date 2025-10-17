package com.datastructurealgorithms.linearsearch;

public class LinearSearchFindMinimumAndMaximum {
	public static void main(String[] args) {
		int[] arr = {2, 4, 6, 3, 5, 8};
		int start = 1;
		int end = 4;
		
		int minimumNumberFromArray = minimum(arr);
		System.out.println(minimumNumberFromArray);
		
		int maximumNumberFromArray = maximum(arr);
		System.out.println(maximumNumberFromArray);

		int minimumNumberFromArrayInRange = minimumInRange(arr, start, end);
		System.out.println(minimumNumberFromArrayInRange);

		int maximumNumberFromArrayInRange = maximumInRange(arr, start, end);
		System.out.println(maximumNumberFromArrayInRange);
	}

	private static int minimum(int[] arr) {
		int minimumNumber = arr[0];
		
		for (int index = 0; index < arr.length; index++) {
			if (arr[index] < minimumNumber) {
				minimumNumber = arr[index];
			}
		}
		
		return minimumNumber;
	}
	
	private static int maximum(int[] arr) {
		int maximumNumber = arr[0];
		
		for (int index = 0; index < arr.length; index++) {
			if (arr[index] > maximumNumber) {
				maximumNumber = arr[index];
			}
		}
		
		return maximumNumber;
	}


	private static int minimumInRange(int[] arr, int start, int end) {
		int minimumNumber = arr[start];

		for (int index = start; index <= end ; index++) {

			if (arr[index] < minimumNumber) {
				minimumNumber = arr[index];
			}
		}

		return minimumNumber;
	}

	private static int maximumInRange(int[] arr, int start, int end) {
		int maximumNumber = arr[start];

		for (int index = start; index <= end ; index++) {

			if (arr[index] > maximumNumber) {
				maximumNumber = arr[index];
			}
		}

		return maximumNumber;
	}


}