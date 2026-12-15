package day19;

import java.util.Arrays;

public class TwoSum2SortedArray {
	public int[] twoSum(int[] numbers, int target) {
		int left = 0;
		int right = numbers.length - 1;
		while (left < right) {
			int twosum = numbers[left] + numbers[right];

			if (twosum == target) {
				return new int[] { left + 1, right + 1 };
			}
			if (twosum > target) {
				right--;
			} else {
				left++;
			}
		}
		return new int[] { -1, -1 };

	}

	public static void main(String[] args) {
		TwoSum2SortedArray twoSumSorted = new TwoSum2SortedArray();

		int[] numbers = { 2, 7, 11, 15 };
		int target = 9;

		int[] result = twoSumSorted.twoSum(numbers, target);

		System.out.println("Result: " + Arrays.toString(result));
	}

}
