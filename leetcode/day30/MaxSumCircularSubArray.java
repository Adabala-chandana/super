package day30;

public class MaxSumCircularSubArray {
	public int maxSubarraySumCircular(int[] nums) {
		int currentmin = nums[0];
		int currentsum = nums[0];
		int minSum = nums[0];
		int totalSum = nums[0];
		int maxSum = nums[0];
		for (int i = 1; i < nums.length; i++) {
			currentsum = Math.max(nums[i], currentsum + nums[i]);
			maxSum = Math.max(maxSum, currentsum);
			currentmin = Math.min(nums[i], currentmin + nums[i]);
			minSum = Math.min(minSum, currentmin);
			totalSum = totalSum + nums[i];
		}
		if (maxSum < 0) {
			return maxSum;
		}

		return Math.max(maxSum, totalSum - minSum);
	}

	public static void main(String[] args) {

		MaxSumCircularSubArray obj = new MaxSumCircularSubArray();

		int[] nums = { 5, -3, 5 };

		int result = obj.maxSubarraySumCircular(nums);

		System.out.println("Maximum Circular Subarray Sum: " + result);
	}
}
