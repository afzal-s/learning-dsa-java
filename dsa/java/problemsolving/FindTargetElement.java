// Two pointers technique

public class FindTargetElement {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 5, 7, 10, 11, 15};
		int target = 15;
		int start = 0;
		int end = arr.length - 1;
		int result = findTargetElementIndex(arr, target, start, end);
		System.out.println(result);
	}

	public static int findTargetElementIndex(int[] arr, int target, int start, int end) {

		while (start < end) {
			int currentSum = arr[start] + arr[end];
			if (currentSum == target) {
				return currentSum;
			} else if (currentSum < target) {
				start++;
			} else {
				end--;
			}
		}

		return -1;
	}

}