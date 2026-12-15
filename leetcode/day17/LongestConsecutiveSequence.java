package day17;

import java.util.HashSet;

public class LongestConsecutiveSequence {
	public int longestConsecutive(int[] nums) {
		HashSet<Integer> set = new HashSet<>();
		int maxLength = 0;
		for (Integer n : nums) {
			set.add(n);
		}
		for (Integer n : set) {
            int length = 0;
			int firstNumber = 0;
			if (!set.contains(n - 1)) {
				firstNumber = n;
				length++;
				while (set.contains(firstNumber + 1)) {
					firstNumber++;
					length++;
				}
			}
			maxLength = Math.max(maxLength, length);
		}
		return maxLength;
	}

	public static void main(String[] args) {
		LongestConsecutiveSequence sol = new LongestConsecutiveSequence();
		int[] nums = { 100, 4, 200, 1, 3, 2 };
		System.out.println(sol.longestConsecutive(nums));
	}
}
