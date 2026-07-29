public class MaximumSumOfSubarray {
	
	public static void main(String[] args) {
		
		int[] nums = {1, 12, -5, -6, 50, 3};
		int size = 3;
		System.out.println(maxSum(nums, size));
	}
	
	public static int maxSum(nums, size) {
		
		sumWindow = 0;
		
		for (i = 0; i < size; i++) {
			sumWindow = sumWindow + nums[i];
		}
		
		int maxSum = sumWindow;
		
		for (i = size; i < nums.length; i++) {
			
			sumWindow = sumWindow + nums[i] - nums[i - size];
			maxSum = Math.max(maxSum, sumWindow);
		}
		
		return maxSum;
	}
}