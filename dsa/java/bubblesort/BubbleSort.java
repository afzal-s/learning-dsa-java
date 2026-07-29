import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		int[] arr = {4, 5, 2, 1, 3};
		bubbleSort(arr);
		System.out.println(Arrays.toString(arr));
	}

	public static void bubbleSort(int[] arr) {
		for (int row = 0; row < arr.length - 1; row++) {
			for (int col = 0; col < arr.length - 1 - row; col++) {
				int temp;
				if (arr[col] > arr[col + 1]) {
					temp = arr[col];
					arr[col] = arr[col + 1];
					arr[col + 1] = temp;
				}
			}
		}

	}
}