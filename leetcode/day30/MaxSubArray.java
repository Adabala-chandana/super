package day30;

public class MaxSubArray {
	    public int maxSubArray(int[] nums) {
	        int maxSum=nums[0];
	        int currentsum=nums[0];
	        for(int i=1;i<nums.length;i++){
	           currentsum=Math.max(nums[i],currentsum+nums[i]);
	           maxSum=Math.max(maxSum,currentsum); 
	        }
	        return maxSum;        
	    }
}
