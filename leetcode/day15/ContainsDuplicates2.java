package day15;

import java.util.HashMap;

public class ContainsDuplicates2 {
	 public boolean containsNearbyDuplicate(int[] nums, int k) {
	        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>(nums.length);
	        int previousIndex=0;
	        for(int i=0;i<nums.length;i++){
	            if(map.containsKey(nums[i])) {
	            	System.out.println(map.get(nums[i]));
	            	previousIndex=map.get(nums[i]);
	            	if((i-previousIndex)<=k) {
	            		return true;
	            	}	
	 	            	map.put(nums[i], i);
	 	            
	            }
	            else {
	            	map.put(nums[i], i);
	            }
	        }
			return false;   
	    }
	 public static void main(String[] args) {

		 ContainsDuplicates2 obj = new ContainsDuplicates2();

	        int[] nums = {1,2,3,1,2,3};
	        int k = 2;

	        boolean result = obj.containsNearbyDuplicate(nums, k);

	        System.out.println("Contains Nearby Duplicate: " + result);
	    }

}
