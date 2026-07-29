import java.util.Arrays;

public class SelectionSort {
	
	public static void main(String[] args) {
		int[] arr = {4, 5, 2, 1, 3};
		selectionSort(arr);
		System.out.println(Arrays.toString(arr));
	}

	public static void selectionSort(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			int smallest = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[smallest] > arr[j]) {
					smallest = j;
				}
			}
			int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
		}
	}
}