package day13;

import java.util.HashMap;

public class GoodNoOfPairs {
	public int numIdenticalPairs(int[] nums) {
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		int totalCount = 0;
		for (int i = 0; i < nums.length; i++) {
			map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
		}
		for (int count : map.values()) {
			totalCount = totalCount + (count * (count - 1)) / 2;
		}
		return totalCount;

	}

}
