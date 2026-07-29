public class FindSecondLargestNumber {
	
	public static void main(String[] args) {
		int[] arr = {25, 16, 38, 10, 35, 48, 20, 50};
		int result = findSecondLargestNumber(arr);
		System.out.println(result);
	}

	public static int findSecondLargestNumber(int[] arr) {

		int largestNumber;
		int secondLargestNumber;

		if (arr[0] > arr[1]) {
			largestNumber = arr[0];
			secondLargestNumber = arr[1];
		} else {
			largestNumber = arr[1];
			secondLargestNumber = arr[0];
		}

		for (int i = 2; i < arr.length; i++) {
			if (arr[i] > largestNumber) {
				secondLargestNumber = largestNumber;
				largestNumber = arr[i];
			} else if (arr[i] > secondLargestNumber) {
				secondLargestNumber = arr[i];
			}
		}

		return secondLargestNumber;
	}
}