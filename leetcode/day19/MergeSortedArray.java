package day19;

import java.util.Arrays;

public class MergeSortedArray {
	public void merge(int[] nums1, int m, int[] nums2, int n) {
		int pointer2 = n - 1;
		int pointerFinal = m + n - 1;
		int pointer1 = m - 1;
		while (pointer1 >= 0 && pointer2 >= 0) {
			if (nums1[pointer1] > nums2[pointer2]) {
				nums1[pointerFinal] = nums1[pointer1];
				pointer1--;
			} else {
				nums1[pointerFinal] = nums2[pointer2];
				pointer2--;
			}
			pointerFinal--;
		}
		while (pointer2 >= 0) {
			nums1[pointerFinal] = nums2[pointer2];
			pointer2--;
			pointerFinal--;
		}

	}

	public static void main(String[] args) {
		MergeSortedArray sol = new MergeSortedArray();

		int[] nums1 = { 1, 2, 3, 0, 0, 0 };
		int m = 3;

		int[] nums2 = { 2, 5, 6 };
		int n = 3;

		sol.merge(nums1, m, nums2, n);

		System.out.println(Arrays.toString(nums1));
	}

}
