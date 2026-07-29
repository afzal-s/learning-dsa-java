public class BinarySearch {
	public static void main(String[] args) {
		int[] arr = {2, 4, 6, 8, 10, 12, 14, 16};
		int target = 14;
		int start = 1;
		int end = arr.length;
		int result = binarySearch(arr, target, start, end);
		System.out.println(result);

	}

	public static int binarySearch(int[] arr, int target, int start, int end) {
		while (start < end) {
			int mid = (start + end) / 2;
			if (target == arr[mid]) {
				return mid;
			}

			if (target < arr[mid]) {
				end = mid - 1;
			} else {
				start = mid + 1;
			}
		}
		return -1;
	}
}